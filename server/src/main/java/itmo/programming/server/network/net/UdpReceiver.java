package itmo.programming.server.network.net;

import itmo.programming.server.utils.ServerLogger;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

/**
 * Модуль приёма подключений (UDP).
 * Получает пакеты от клиентов через уже открытый канал.
 */
public class UdpReceiver {
    private final DatagramChannel channel;
    private final ByteBuffer buffer;
    private final long timeout = 10;
    private final int magicNumber = 1024;

    /**
     * Constructor.
     *
     * @param channel       канал для приёма UDP-пакетов.
     * @param maxPacketSize максимальный размер UDP-пакета.
     */
    public UdpReceiver(DatagramChannel channel, int maxPacketSize) {
        this.channel = channel;
        this.buffer = ByteBuffer.allocate(Math.max(magicNumber, maxPacketSize));
    }

    /**
     * Ожидание и приём UDP-пакета от клиента.
     *
     * @return полученный пакет с адресом клиента и полезной нагрузкой.
     *
     * @throws IOException ошибка при приёме данных.
     */
    public ReceivedPacket receive() throws IOException, InterruptedException {
        buffer.clear();
        final SocketAddress addr = channel.receive(buffer);

        if (addr == null) {
            Thread.sleep(timeout);
            return null;
        }
        buffer.flip();
        if (!buffer.hasRemaining()) {
            return null;
        }
        ServerLogger.logNewConnection(addr);
        ServerLogger.setClientAddress(addr);
        final byte[] data = new byte[buffer.remaining()];
        buffer.get(data);
        return new ReceivedPacket(addr, data);
    }
}
