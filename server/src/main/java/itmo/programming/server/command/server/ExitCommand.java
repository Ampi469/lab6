package itmo.programming.server.command.server;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.server.manager.FileManager;
import itmo.programming.server.utils.ServerLogger;

/**
 * Команда - exit.
 * Действие - завершение работы сервера (с сохранением в файл).
 */
public class ExitCommand extends ServerCommand {
    private final FileManager fileManager;

    /**
     * Constructor.
     *
     * @param fileManager file manager.
     */
    public ExitCommand(FileManager fileManager) {
        this.name = "exit";
        this.fileManager = fileManager;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        final SaveCommand saveCommand = new SaveCommand(fileManager);
        saveCommand.execute(request);
        ServerLogger.logInfo("Завершение работы сервера по команде exit.");
        System.exit(0);
        return null;
    }

    @Override
    public String toString() {
        return " -> Завершить программу (с сохранением в файл)";
    }

}
