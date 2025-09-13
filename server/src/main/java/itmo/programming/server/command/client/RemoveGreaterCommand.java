package itmo.programming.server.command.client;

import itmo.programming.model.Ticket;
import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;

/**
 * Команда - remove_greater.
 * Действие - вывести первый элемент в коллекции.
 */
public class RemoveGreaterCommand implements BaseCommand {
    CollectionManager collection;

    /**
     * Constructor.
     *
     * @param collection collection.
     */
    public RemoveGreaterCommand(CollectionManager collection) {
        this.collection = collection;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        if (request.getCommandObject() == null
                || !(request.getCommandObject() instanceof Ticket)) {
            return new Response("Отсутствует тикет для удаления", ResponseStatus.ERROR);
        }
        if (collection.getCollectionSize() != 0) {
            collection.removeGreater(collection, (Ticket) request.getCommandObject());
            return new Response("Все элементы выше заданного удалены!", ResponseStatus.OK);
        } else {
            return new Response("Коллекция пуста", ResponseStatus.NO_CONTENT);
        }
    }

    @Override
    public String toString() {
        return " -> Удалить из коллекции все элементы"
                + ", превышающие заданный. Нужно будет ввести ticket";
    }
}
