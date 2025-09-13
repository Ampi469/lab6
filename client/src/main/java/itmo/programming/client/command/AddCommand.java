package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.factory.TicketCreate;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.Response;

/**
 * Команда - Add.
 * Действие - создать новый элемент.
 */
public class AddCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Конструктор.
     *
     * @param console console.
     * @param client  collection.
     */
    public AddCommand(ConsoleManager console, Client client) {
        this.console = console;
        this.client = client;
    }

    /**
     * Исполнение.
     *
     * @param args args.
     */
    @Override
    public int execute(String[] args) {
        if (args.length != 0) {
            console.printErr("Команда не принимает аргументы");
            return 1;
        }
        final Ticket ticket = new TicketCreate(console).build();
        console.println("");
        final Response response = client.sendCommand("add", null, ticket);
        if (response.isSuccess()) {
            console.println("Элемент добавлен в коллекцию");
            return 0;
        } else {
            console.println("Произошла ошибка элемент не был добавлен. Ошибка "
                    + response.getStatus().toString());
            return 1;
        }

    }

    @Override
    public String toString() {
        return " -> Добавить новый элемент в коллекцию";
    }
}
