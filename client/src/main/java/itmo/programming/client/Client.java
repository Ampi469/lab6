package itmo.programming.client;


import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.requests.CommandName;
import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;

/**
 * Клиент для взаимодействия с сервером по UDP.
 */
public class Client {
    private final InetAddress serverAddress;
    private final int serverPort;
    private final DatagramSocket socket;
    private final int timeout = 3000;
    private final int maxRetries = 3;
    private final int bufferSize = 65535;
    private final ConsoleManager console;

    /**
     * Конструктор клиента.
     *
     * @param host адрес сервера.
     * @param port порт сервера.
     *
     * @throws IOException ошибка при создании сокета.
     */
    public Client(String host, int port) throws IOException {
        this.serverAddress = InetAddress.getByName(host);
        this.serverPort = port;
        this.socket = new DatagramSocket();
        socket.setSoTimeout(timeout);
        console = new ConsoleManager();
    }

    /**
     * Отправка команды на сервер и получение ответа.
     *
     * @param commandName имя команды.
     * @param argument    аргумент команды (может быть null).
     * @param object      объект для команды (может быть null).
     *
     * @return ответ от сервера.
     */
    public Response sendCommand(String commandName, String argument, Serializable object) {
        try {
            final CommandName cmdName = CommandName.fromString(commandName);
            if (cmdName == null) {
                System.out.println("Неизвестная команда: " + commandName);
                return null;
            }

            final Request request = (object != null)
                    ? new Request(cmdName, argument, object)
                    : new Request(cmdName, argument);

            // сериализация запроса
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            final ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(request);
            oos.flush();
            final byte[] data = baos.toByteArray();

            // отправка
            final DatagramPacket packet = new DatagramPacket(data, data.length,
                    serverAddress, serverPort);
            socket.send(packet);

            // приём ответа
            final byte[] buffer = new byte[bufferSize];
            final DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
            socket.receive(responsePacket);
            final ByteArrayInputStream bais = new ByteArrayInputStream(responsePacket.getData(),
                    0, responsePacket.getLength());
            final ObjectInputStream ois = new ObjectInputStream(bais);
            return (Response) ois.readObject();

        } catch (SocketTimeoutException e) {
            console.printErr("Сервер не ответил (таймаут).");
            return new Response("Сервер не отвечает", ResponseStatus.ERROR);
        } catch (IOException e) {
            console.printErr("Ошибка ввода-вывода: " + e.getMessage());
            return new Response("Ошибка клиента: " + e.getMessage(), ResponseStatus.ERROR);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (ClassCastException e) {
            console.printErr("Ошибка десериализации: неверный тип объекта");
            return new Response("Ошибка формата данных", ResponseStatus.ERROR);

        }
    }
}
