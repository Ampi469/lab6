package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;

/**
 * Команда - clear.
 * Действие - очистка коллекции.
 */
public class ClearCommand implements BaseCommand {

    CollectionManager collection;

    /**
     * Конструктор.
     *
     * @param collection collection.
     */
    public ClearCommand(CollectionManager collection) {

        this.collection = collection;
    }

    /**
     * Исполнение.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        if (collection.getCollectionSize() == 0) {
            return new Response("Коллекция уже пуста!", ResponseStatus.NO_CONTENT);
        }
        collection.clear();
        return new Response("Коллекция очищена!", ResponseStatus.OK);
    }

    @Override
    public String toString() {
        return "-> чистить коллекцию";
    }
}
