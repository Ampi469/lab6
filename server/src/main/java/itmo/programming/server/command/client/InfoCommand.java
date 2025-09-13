package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.CollectionInfo;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;
import java.util.ArrayList;

/**
 * Команда - info.
 * Действие - вывести первый элемент в коллекции.
 */
public class InfoCommand implements BaseCommand {
    CollectionManager collection;

    /**
     * Constructor.
     *
     * @param collection collection.
     */
    public InfoCommand(CollectionManager collection) {
        this.collection = collection;
    }

    /**
     * Execution.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        final CollectionInfo collectionInfo = new CollectionInfo(collection.initTime,
                collection.getTypeOfCollections(), (collection.getCollectionSize()),
                new ArrayList<>(collection.getCollection()));
        return new Response("Информация о коллекции", ResponseStatus.OK, collectionInfo);
    }

    @Override
    public String toString() {
        return " -> вывести в стандартный поток вывода информацию о коллекции "
                + "(тип, дата инициализации, количество элементов и т.д.)";
    }
}
