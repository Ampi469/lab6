package itmo.programming.server.command.client;

import itmo.programming.model.Ticket;
import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;
import itmo.programming.server.utils.ServerLogger;
import java.util.Date;

/**
 * Команда - update.
 * Действие - вывести первый элемент в коллекции.
 */
public class UpdateIdCommand implements BaseCommand {
    private final CollectionManager collection;

    /**
     * Constrictor.
     *
     * @param collection collection.
     */
    public UpdateIdCommand(CollectionManager collection) {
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
                || (request.getCommandObject().getClass() != Ticket.class)
                || request.getCommandArgument() == null) {
            return new Response("Отсутствует тикет для обновления", ResponseStatus.ERROR);
        }
        try {
            final long id = Long.parseLong(request.getCommandArgument());
            if (collection.findById(id) == null) {
                return new Response("Элемента с таким индексом не существует!",
                        ResponseStatus.ERROR);
            } else {
                final Ticket ticket = (Ticket) request.getCommandObject();
                ticket.setId(id);
                ticket.setCreationDate(new Date());
                collection.updateById(id, ticket);
                return new Response("Элемент обновлен!", ResponseStatus.OK);
            }
        } catch (NumberFormatException e) {
            ServerLogger.logError("Неверный формат", e);
            return new Response("Неверный формат id", ResponseStatus.ERROR);
        }
    }

    @Override
    public String toString() {
        return "id -> обновить элемент из коллекции по его id";
    }
}
