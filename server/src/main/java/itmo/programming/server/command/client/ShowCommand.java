package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;
import java.util.ArrayList;

/**
 * Команда - show.
 * Действие - вывести первый элемент в коллекции.
 */
public class ShowCommand implements BaseCommand {
    CollectionManager collection;

    /**
     * Constructor.
     *
     * @param collection collection.
     */
    public ShowCommand(CollectionManager collection) {
        this.collection = collection;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        return new Response("Вывод всех элементов коллекции", ResponseStatus.OK,
                new ArrayList<>(collection.getCollection()));
    }

    @Override
    public String toString() {
        return " -> Вывести в стандартный поток вывода все элементы "
                + "коллекции в строковом представлении";
    }
}
