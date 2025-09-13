package itmo.programming.server.network.core;


import itmo.programming.model.Ticket;
import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.command.client.ServerCommandFactory;
import itmo.programming.server.manager.ValidationManager;
import itmo.programming.server.utils.ServerLogger;

/**
 * Модуль обработки полученных команд.
 * Инкапсулирует фабрику команд и работу с коллекцией.
 */
public class RequestProcessor {
    private final ServerCommandFactory commandFactory;

    /**
     * Конструктор.
     *
     * @param commandFactory фабрика команд.
     */
    public RequestProcessor(ServerCommandFactory commandFactory) {
        this.commandFactory = commandFactory;
    }

    /**
     * Обработка запроса и формирование ответа.
     *
     * @param request запрос клиента.
     *
     * @return ответ сервера.
     */
    public Response process(Request request) {
        try {
            final BaseCommand cmd = commandFactory.getClientCommand(request.getCommandName());
            ServerLogger.logRequestReceived(request);
            if (cmd == null) {
                return new Response("Неизвестная команда", ResponseStatus.ERROR);
            }

            if (request.getCommandObject() != null && (request.getCommandObject()
                    instanceof Ticket)) {
                if (!ValidationManager.isValidCoordinates((Ticket) request.getCommandObject())) {
                    return new Response("Ошибка валидации объекта команды",
                            ResponseStatus.ERROR);
                }
            }
            return cmd.execute(request);
        } catch (ClassCastException e) {
            ServerLogger.logError("Ошибка приведения типа", e);
            return new Response("Ошибка формата данных", ResponseStatus.ERROR);
        } catch (NullPointerException e) {
            ServerLogger.logError("NullPointerException при обработке запроса", e);
            return new Response("Внутренняя ошибка сервера", ResponseStatus.ERROR);
        } catch (IllegalArgumentException e) {
            ServerLogger.logError("Неверные аргументы команды", e);
            return new Response("Неверные аргументы: " + e.getMessage(), ResponseStatus.ERROR);
        }

    }
}

