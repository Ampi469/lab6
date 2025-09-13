package itmo.programming.server.command.server;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.manager.FileManager;
import itmo.programming.server.utils.ServerLogger;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Команда - save.
 * Действие - сохранить коллекцию в файл.
 */
public class SaveCommand extends ServerCommand {
    private final FileManager fileManager;

    /**
     * Constructor.
     *
     * @param fileManager fileManager.
     */
    public SaveCommand(FileManager fileManager) {
        this.name = "save";
        this.fileManager = fileManager;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        try {
            fileManager.writeCollection();
            return new Response("Коллекция сохранена в файл", ResponseStatus.OK);
        } catch (FileNotFoundException e) {
            ServerLogger.logError("Файл не найден или нет прав доступа", e);
            return new Response("Ошибка: файл не найден или нет прав доступа",
                    ResponseStatus.ERROR);
        } catch (SecurityException e) {
            ServerLogger.logError("Нет прав на запись в файл", e);
            return new Response("Ошибка: нет прав на запись в файл", ResponseStatus.ERROR);
        } catch (IOException e) {
            ServerLogger.logError("Ошибка ввода-вывода при записи файла", e);
            return new Response("Ошибка записи файла", ResponseStatus.ERROR);
        } finally {
            ServerLogger.logError("Неожиданная ошибка при сохранении коллекции");
            return new Response("Неожиданная ошибка при сохранении", ResponseStatus.ERROR);

        }
    }

    @Override
    public String toString() {
        return " -> Сохранить коллекцию в файл";
    }
}
