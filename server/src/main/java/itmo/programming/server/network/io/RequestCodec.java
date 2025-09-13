package itmo.programming.server.network.io;


import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.server.utils.ServerLogger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Модуль чтения/записи запросов и ответов.
 * Отвечает за (де)сериализацию объектов в байты для UDP.
 */
public class RequestCodec {

    /**
     * Десериализация запроса из массива байт.
     *
     * @param data байтовый массив.
     *
     * @return объект Request.
     *
     * @throws IOException ошибка ввода-вывода.
     *
     * @throws ClassNotFoundException класс не найден.
     */
    public Request readRequest(byte[] data) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return (Request) ois.readObject();
        }
    }

    /**
     * Сериализация ответа в массив байт.
     *
     * @param response объект Response.
     *
     * @return массив байт.
     *
     * @throws IOException ошибка сериализации.
     */
    public byte[] writeResponse(Response response) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ServerLogger.logResponseSent(response);
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(response);
            oos.flush();
            return baos.toByteArray();
        }
    }
}
