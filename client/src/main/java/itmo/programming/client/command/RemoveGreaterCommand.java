package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.factory.TicketCreate;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;

/**
 * Команда - remove_greater.
 * Действие - вывести первый элемент в коллекции.
 */
public class RemoveGreaterCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public RemoveGreaterCommand(ConsoleManager console, Client client) {
        this.console = console;
        this.client = client;
    }

    /**
     * Execution.
     *
     * @param args args.
     */
    @Override
    public int execute(String[] args) {
        if (args.length != 0) {
            console.printErr("Команда не принимает аргументы");
            return 0;
        }
        final Ticket ticket = new TicketCreate(console).build();
        final Response response = client.sendCommand("remove_greater", null, ticket);

        if (response == null) {
            console.printErr("Сервер недоступен");
            return 1;
        }


        if (response.isSuccess()) {
            console.println("Все элементы выше заданного удалены");
            return 0;
        } else if (ResponseStatus.NO_CONTENT == response.getStatus()) {
            console.println("Коллекция итак пуста");
            return 0;
        } else {
            console.printErr("Тикет невалидный");
            return 1;
        }

    }

    @Override
    public String toString() {
        return " -> Удалить из коллекции все элементы, превышающие заданный";
    }
}
