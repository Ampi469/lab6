package itmo.programming.server.command.client;

import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.manager.CollectionManager;

/**
 * Команда - find_by_id.
 * Действие - вывести элемент коллекции, значение поля id которого равно заданному.
 */
public class FindByIdCommand implements BaseCommand {
    CollectionManager collectionManager;

    /**
     * Constructor.
     *
     * @param collectionManager collectionManager.
     */
    public FindByIdCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response execute(Request request) {
        if (!request.hasArgument()) {
            return new Response("Отсутствует аргумент", ResponseStatus.NO_CONTENT);
        }
        try {
            final long id = Long.parseLong(request.getCommandArgument());
            final var ticket = collectionManager.findById(id);
            if (ticket != null) {
                return new Response("Элемент с id " + id + " найден", ResponseStatus.OK, ticket);
            } else {
                return new Response("Элемента с таким id нет в коллекции",
                        ResponseStatus.NO_CONTENT);
            }
        } catch (NumberFormatException e) {
            return new Response("Формат введённого id некорректен", ResponseStatus.ERROR);
        } catch (ArrayIndexOutOfBoundsException e) {
            return new Response("После команды должен следовать аргумент", ResponseStatus.ERROR);
        }
    }

    @Override
    public String toString() {
        return "-> Найти элемент по ID";
    }
}
