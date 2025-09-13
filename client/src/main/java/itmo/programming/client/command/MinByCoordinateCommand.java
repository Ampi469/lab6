package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.Response;

/**
 * Команда - min_coordinates.
 * Действие - вывести первый элемент в коллекции.
 */
public class MinByCoordinateCommand implements BaseCommand {

    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public MinByCoordinateCommand(ConsoleManager console, Client client) {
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
            return 1;
        }
        final Response response = client.sendCommand("min_coordinates", null, null);

        if (response == null) {
            console.printErr("Сервер недоступен");
            return 1;
        }

        if (response.isSuccess()) {
            final Ticket minTicket = response.getDataAs(Ticket.class);
            if (minTicket != null) {
                console.println("Элемент из коллекции, значение "
                        + "поля coordinates является минимальным: "
                        + minTicket.toString());
                return 0;
            } else {
                console.printErr("Ошибка: неверный формат данных от сервера");
                return 1;
            }
        } else {
            console.println("Коллекция пуста");
            return 1;
        }

    }

    @Override
    public String toString() {
        return " -> Вывести любой объект из коллекции, "
                + "значение поля coordinates которого является минимальным";
    }
}
