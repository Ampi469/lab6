package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;
import itmo.programming.server.utils.ServerLogger;

/**
 * Команда - remove_by_id.
 * Действие - вывести первый элемент в коллекции.
 */
public class RemoveByIdCommand implements BaseCommand {
    CollectionManager collection;

    /**
     * Constructor.
     *
     * @param collection collection.
     */
    public RemoveByIdCommand(CollectionManager collection) {
        this.collection = collection;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        if (!request.hasArgument()) {
            return new Response("Отсутствует аргумент", ResponseStatus.NO_CONTENT);
        }
        try {
            final long id = Integer.parseInt(request.getCommandArgument());
            if (collection.removeById(id)) {
                return new Response("Элемент с id " + id + " удалён", ResponseStatus.OK);
            } else {
                return new Response("Элемента с таким id нет в коллекции",
                        ResponseStatus.NO_CONTENT);
            }
        } catch (NumberFormatException e) {
            ServerLogger.logError("Формат введённого id некорректен", e);
            return new Response("Формат введённого id некорректен", ResponseStatus.ERROR);
        } catch (ArrayIndexOutOfBoundsException e) {
            ServerLogger.logError("После команды должен следовать аргумент", e);
            return new Response("После команды должен следовать аргумент", ResponseStatus.ERROR);
        }
    }

    @Override
    public String toString() {
        return "id -> Удалить элемент из коллекции по его id";
    }
}
