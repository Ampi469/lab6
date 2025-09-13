package itmo.programming.server.command.server;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.command.client.ServerCommandFactory;
import itmo.programming.server.utils.ServerLogger;
import java.io.Serializable;

/**
 * Команда - help.
 * Действие - вывести все доступные команды.
 */
public class HelpCommand implements BaseCommand {
    ServerCommandFactory factory;

    /**
     * Constructor.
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
        ServerLogger.logInfo("Все доступные команды:");
        factory.getAllServerCommandsWithDescriptions().forEach((name, command) -> {
            ServerLogger.logInfo(name + command.toString());
        });
        return new Response("Все команды, которые работают на сервере",
                ResponseStatus.OK, (Serializable) factory.getAllClientCommandsWithDescriptions());
    }

    @Override
    public String toString() {
        return " -> Вывести все доступные команды";
    }
}
