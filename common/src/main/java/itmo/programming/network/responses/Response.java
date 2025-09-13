package itmo.programming.network.responses;

import java.io.Serializable;

/**
 * Класс ответа сервера.
 */
public class Response implements Serializable {
    private final String message;
    private final ResponseStatus status;
    private final Serializable data;

    /**
     * Constructor.
     *
     * @param message message.
     * @param status  status.
     */
    public Response(String message, ResponseStatus status) {
        this.message = message;
        this.status = status;
        this.data = null;
    }

    /**
     * Constructor.
     *
     * @param message message.
     * @param status  status.
     * @param data    data.
     */
    public Response(String message, ResponseStatus status, Serializable data) {
        this.message = message;
        this.status = status;
        this.data = data;
    }

    /**
     * Getters.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Get status.
     *
     * @return status.
     */
    public ResponseStatus getStatus() {
        return status;
    }

    /**
     * Get data.
     *
     * @return data.
     */
    public Object getData() {
        return data;
    }

    /**
     * Проверка успешности выполнения команды.
     *
     * @return true если OK, false ошибка.
     */
    public boolean isSuccess() {
        return status == ResponseStatus.OK;
    }

    /**
     * Get data специальный класс.
     *
     * @param clazz class.
     * @param <T>   type.
     * @return data as T or null if not possible.
     */

    public <T> T getDataAs(Class<T> clazz) {
        if (data != null && clazz.isAssignableFrom(data.getClass())) {
            return clazz.cast(data);
        }
        return null;
    }
}
