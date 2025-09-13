package itmo.programming.network.responses;

import java.io.Serializable;

/**
 * Класс ответа сервера.
 */
public enum ResponseStatus implements Serializable {
    OK,
    ERROR,
    EXIT,
    AUTH_ERROR,
    NO_CONTENT,
}
