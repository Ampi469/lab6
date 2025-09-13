package itmo.programming.server.network.net;

import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

/**
 * Модуль отправки ответов клиенту (UDP).
 */
public class UdpSender {
    private final DatagramChannel channel;

    /**
     * Конструктор.
     *
     * @param channel канал.
     */
    public UdpSender(DatagramChannel channel) {
        this.channel = channel;
    }

    /**
     * Отправка массива байт клиенту.
     *
     * @param data данные ответа.
     *
     * @param clientAddress адрес клиента.
     *
     * @throws IOException ошибка при отправке.
     */
    public void send(byte[] data, SocketAddress clientAddress) throws IOException {
        final ByteBuffer out = ByteBuffer.wrap(data);
        channel.send(out, clientAddress);
    }
}

