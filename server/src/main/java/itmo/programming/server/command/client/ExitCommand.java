package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;

/**
 * Команда - execute_script.
 * Действие - считать и исполнить скрипт из указанного файла.
 */
public class ExitCommand implements BaseCommand {
    /**
     * Constructor.
     *
     * @param request request
     */
    @Override
    public Response execute(Request request) {

        return new Response("Реализация происходит на клиенте", ResponseStatus.OK);
    }

    @Override
    public String toString() {
        return " -> Завершить программу (без сохранения в файл)";
    }

}
