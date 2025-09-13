package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;
import java.io.Serializable;

/**
 * Команда - order_type.
 * Действие - вывести первый элемент в коллекции.
 */
public class PrintFieldDescendingTypeCommand implements BaseCommand {
    CollectionManager collection;

    /**
     * Constructor.
     *
     *
     * @param collection collection.
     */
    public PrintFieldDescendingTypeCommand(
            CollectionManager collection) {

        this.collection = collection;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        if (!(collection.getCollectionSize() == 0)) {
            return new Response("Значения поля type всех элементов в порядке убывания выведены",
                    ResponseStatus.OK, (Serializable) collection.getOrderedByType(collection));
        } else {
            return new Response("Коллекция пуста", ResponseStatus.NO_CONTENT);
        }
    }

    @Override
    public String toString() {
        return " -> Вывести значения поля type всех элементов в порядке убывания";
    }
}
