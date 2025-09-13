package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import java.io.Serializable;

/**
 * Команда - help.
 * Действие - вывести первый элемент в коллекции.
 */
public class HelpCommand implements BaseCommand {
    ServerCommandFactory factory;

    /**
     * Constructor.
     *
     * @param factory factory.
     */
    public HelpCommand(ServerCommandFactory factory) {
        this.factory = factory;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        return new Response("Все команды которые есть у сервера",
                ResponseStatus.OK,
                (Serializable) factory.getAllClientCommandsWithDescriptions());
    }

    @Override
    public String toString() {
        return " -> Вывести все доступные команды";
    }
}
