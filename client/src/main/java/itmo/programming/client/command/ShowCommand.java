package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.responses.Response;
import java.util.Collection;

/**
 * Команда - show.
 * Действие - вывести первый элемент в коллекции.
 */
public class ShowCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public ShowCommand(ConsoleManager console, Client client) {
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
        final Response response = client.sendCommand("show", null, null);
        if (response == null) {
            console.printErr("Сервер недоступен");
            return 1;
        }

        if (response.isSuccess() && response.getData() != null) {
            if (response.getData() instanceof Collection) {
                final Collection<?> collection = (Collection<?>) response.getData();
                if (collection.isEmpty()) {
                    console.println("Коллекция пуста");
                    return 1;
                }
                for (Object o : collection) {
                    console.println(o.toString());
                }
            }
            return 0;
        } else {
            console.printErr("Коллекция пуста");
            return 1;
        }
    }

    @Override
    public String toString() {
        return " -> Вывести в стандартный поток вывода все элементы "
                + "коллекции в строковом представлении";
    }
}
