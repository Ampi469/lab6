package itmo.programming.server.network;

import itmo.programming.network.responses.Response;
import itmo.programming.server.command.client.ServerCommandFactory;
import itmo.programming.server.manager.CollectionManager;
import itmo.programming.server.manager.FileManager;
import itmo.programming.server.manager.IdManager;
import itmo.programming.server.managment.ConsoleReaderThread;
import itmo.programming.server.network.core.RequestProcessor;
import itmo.programming.server.network.io.RequestCodec;
import itmo.programming.server.network.net.ReceivedPacket;
import itmo.programming.server.network.net.UdpReceiver;
import itmo.programming.server.network.net.UdpSender;
import itmo.programming.server.utils.ServerLogger;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.StandardSocketOptions;
import java.nio.channels.DatagramChannel;

/**
 * Главный серверный класс (однопоточн.).
 * Склеивает модули: приём → чтение → обработка → отправка.
 */
public class Server {
    private static final int MAX_PACKET = 65507;

    private final int port;
    private final DatagramChannel channel;

    private final UdpReceiver receiver;
    private final UdpSender sender;
    private final RequestCodec codec;
    private final RequestProcessor processor;

    // инфраструктура из твоего рабочего кода
    private final CollectionManager collectionManager;
    private final FileManager fileManager;
    private final ServerCommandFactory serverCommandFactory;

    /**
     * Конструктор сервера.
     *
     * @param port порт.
     * @throws IOException исключение ввода-вывода.
     */
    public Server(int port) throws IOException {
        this.port = port;

        // СЕТЕВОЙ КАНАЛ (один на все модули)
        this.channel = DatagramChannel.open();
        this.channel.setOption(StandardSocketOptions.SO_REUSEADDR, true);
        this.channel.bind(new InetSocketAddress(port));
        this.channel.configureBlocking(true);

        ServerLogger.logServerStart(port);

        // ДОМЕННАЯ ИНИЦИАЛИЗАЦИЯ
        this.collectionManager = new CollectionManager();
        this.fileManager = new FileManager(System.getenv("JSON_PATH"), collectionManager);
        this.fileManager.readCollection(collectionManager);
        IdManager.setCollectionManager(collectionManager);

        // КОМАНДЫ ИНФРАСТРУКТУРЫ
        this.serverCommandFactory = new ServerCommandFactory();
        final Thread readerThread = new Thread(new ConsoleReaderThread());
        readerThread.setDaemon(false);
        readerThread.start();

        // СЕТЕВОЙ МОДУЛЬ
        this.receiver = new UdpReceiver(channel, MAX_PACKET);
        this.sender = new UdpSender(channel);
        this.codec = new RequestCodec();
        final ServerCommandFactory clientFactory = new ServerCommandFactory(collectionManager,
                serverCommandFactory, fileManager);
        this.processor = new RequestProcessor(clientFactory);

    }

    /**
     * Основной однопоточный цикл: приём → чтение → обработка → отправка.
     */
    public void start() {
        while (true) {
            try {
                final ReceivedPacket packet = receiver.receive();
                if (packet == null) {
                    continue;
                }
                final var request = codec.readRequest(packet.getPayload());
                final  Response response = processor.process(request);
                final byte[] data = codec.writeResponse(response);
                sender.send(data, packet.getClientAddress());
            } catch (IOException e) {
                ServerLogger.logError("Ошибка ввода-вывода при работе с сетью", e);
            } catch (IllegalArgumentException e) {
                ServerLogger.logError("Некорректные данные в запросе", e);
            } catch (NullPointerException e) {
                ServerLogger.logError("Null pointer при обработке запроса", e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
