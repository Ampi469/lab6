package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;

/**
 * Команда - first_element.
 * Действие - вывести первый элемент в коллекции.
 */
public class FirstCommand implements BaseCommand {

    CollectionManager collection;

    /**
     * Constructor.
     *
     * @param collection collection.
     */
    public FirstCommand(CollectionManager collection) {
        this.collection = collection;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        if (!collection.getCollection().isEmpty()) {
            return new Response("Элемент есть", ResponseStatus.OK, collection.firstElement());
        } else {
            return new Response("Коллекция пуста", ResponseStatus.NO_CONTENT);
        }
    }

    @Override
    public String toString() {
        return " -> Вывести первый элемент коллекции";
    }
}
