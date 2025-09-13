package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.Response;

/**
 * Команда - first_element.
 * Действие - вывести первый элемент в коллекции.
 */
public class FirstCommand implements BaseCommand {

    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public FirstCommand(ConsoleManager console, Client client) {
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
        final Response response = client.sendCommand("first_element", null, null);
        if (response.isSuccess()) {
            console.println("Первый элемент коллекции: "
                    + ((Ticket) response.getData()).toString());
            return 0;
        } else {
            console.println("Коллекция пуста");
            return 1;
        }
    }

    @Override
    public String toString() {
        return " -> Вывести первый элемент коллекции";
    }
}
