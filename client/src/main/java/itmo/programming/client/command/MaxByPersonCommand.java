package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.Response;

/**
 * Команда - max_person.
 * Действие - вывести первый элемент в коллекции.
 */
public class MaxByPersonCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public MaxByPersonCommand(ConsoleManager console, Client client) {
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
            console.printErr("Команда не принимает аргументы!");
            return 1;
        }

        final Response response = client.sendCommand("max_person", null, null);

        if (response == null) {
            console.printErr("Сервер недоступен");
            return 1;
        }

        if (response.isSuccess()) {
            final Ticket maxTicket = response.getDataAs(Ticket.class);
            if (maxTicket != null) {
                console.println("Элемент с наибольшим значением полей Person:");
                console.println(maxTicket.toString());
                return 0;
            } else {
                console.printErr("Ошибка: неверный формат данных от сервера");
                return 1;
            }
        } else {
            console.println(response.getMessage());
            return 0;
        }

    }

    @Override
    public String toString() {
        return " -> Вывести любой объект из коллекции, "
                + "значение поля person которого является максимальным";
    }
}
