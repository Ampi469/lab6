package itmo.programming.server.network.net;

import java.net.SocketAddress;

/**
 * DTO с данными от клиента.
 */
public class ReceivedPacket {
    private final SocketAddress clientAddress;
    private final byte[] payload;

    /**
     * Конструктор.
     *
     * @param clientAddress адрес клиента.
     * @param payload       полезная нагрузка.
     */
    public ReceivedPacket(SocketAddress clientAddress, byte[] payload) {
        this.clientAddress = clientAddress;
        this.payload = payload;
    }

    /**
     * Геттеры.
     */
    public SocketAddress getClientAddress() {
        return clientAddress;
    }

    /**
     * Get payload.
     *
     * @return payload.
     */
    public byte[] getPayload() {
        return payload;
    }
}

