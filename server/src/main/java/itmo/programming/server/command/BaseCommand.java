package itmo.programming.server.command;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;

/**
 * Интерфейс обычной команды.
 */
public interface BaseCommand {

    /**
     * Исполнение.
     *
     * @param request request.
     */
    Response execute(Request request);
}
