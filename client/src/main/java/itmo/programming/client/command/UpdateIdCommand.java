package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.factory.TicketCreate;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.Response;

/**
 * Команда - update.
 * Действие - вывести первый элемент в коллекции.
 */
public class UpdateIdCommand implements BaseCommand {
    private final ConsoleManager console;
    private final Client client;

    /**
     * Constrictor.
     *
     * @param console console.
     * @param client  client.
     */
    public UpdateIdCommand(ConsoleManager console, Client client) {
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
        if (args.length != 1) {
            console.printErr("Коллекция не принимает аргументы");
            return 1;
        }
        try {
            final long id = Long.parseLong(args[0]);
            Response response = client.sendCommand("FIND_BY_ID", String.valueOf(id), null);
            if (!response.isSuccess()) {
                console.printErr("Элемента с таким индексом не существует!");
                return 1;
            }
            final Ticket ticket = new TicketCreate(console).build();
            response = client.sendCommand("update", String.valueOf(id), ticket);

            if (response == null) {
                console.printErr("Сервер недоступен");
                return 1;
            }

            if (response.isSuccess()) {
                console.println("Значение элемента по id: " + args[0] + " обновлено!");
                return 0;
            } else {
                console.printErr("Коллекция пуста");
                return 1;
            }

        } catch (NumberFormatException e) {
            console.printErr("Неверный формат! Введите число (id)");
            return 1;
        }
    }

    @Override
    public String toString() {
        return " -> обновить элемент из коллекции по его id";
    }
}
