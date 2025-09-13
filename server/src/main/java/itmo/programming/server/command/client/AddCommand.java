package itmo.programming.server.command.client;


import itmo.programming.model.Ticket;
import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;
import itmo.programming.server.manager.IdManager;
import java.util.Date;

/**
 * Команда - Add.
 * Действие - создать е=новый элемент.
 */
public class AddCommand implements BaseCommand {
    CollectionManager collection;

    /**
     * Конструктор.
     *
     * @param collection collection.
     */
    public AddCommand(CollectionManager collection) {
        this.collection = collection;
    }

    /**
     * Исполнение.
     *
     * @param request request.
     */
    @Override
    public Response execute(Request request) {
        if (request.getCommandObject() == null) {
            return new Response("Для команды add требуется объект Ticket", ResponseStatus.ERROR);
        }

        if (!(request.getCommandObject() instanceof Ticket)) {
            return new Response("Неверный тип данных. Ожидается Ticket", ResponseStatus.ERROR);
        }
        try {
            final Ticket ticket = (Ticket) request.getCommandObject();

            ticket.setId(IdManager.createId());
            ticket.setCreationDate(new Date());
            collection.add(ticket);

            return new Response("Ticket добавлен успешно. ID: " + ticket.getId()
                    + ", Name: " + ticket.getName(), ResponseStatus.OK);

        } catch (ClassCastException e) {
            return new Response("Ошибка добавления ticket: "
                    + e.getMessage(), ResponseStatus.ERROR);
        }
    }

    @Override
    public String toString() {
        return " -> Добавить новый элемент в коллекцию";
    }
}
