package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;

/**
 * Команда - min_coordinates.
 * Действие - Вывести любой объект из коллекции значение поля coordinates
 * которого является минимальным
 */
public class MinByCoordinateCommand implements BaseCommand {

    CollectionManager collection;

    /**
     * Constructor.
     *
     * @param collection collection.
     */
    public MinByCoordinateCommand(CollectionManager collection) {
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
            return new Response("Элемент с минимальным coordinates найден",
                    ResponseStatus.OK, collection.minOfCoordinates());
        } else {
            return new Response("Коллекция пуста", ResponseStatus.NO_CONTENT);
        }
    }

    @Override
    public String toString() {
        return " -> Вывести любой объект из коллекции, "
                + "значение поля coordinates которого является минимальным";
    }
}
