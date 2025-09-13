package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;

/**
 * Команда - execute_script.
 * Действие - считать и исполнить скрипт из указанного файла.
 */
public class ExecuteScriptCommand implements BaseCommand {
    /**
     * Constructor.
     *
     * @param request request
     */
    @Override
    public Response execute(Request request) {
        return new Response("execute_script command реализовывается на сервере", ResponseStatus.OK);
    }

    @Override
    public String toString() {
        return " fileName -> Считать и исполнить скрипт из указанного файла.";
    }
}
