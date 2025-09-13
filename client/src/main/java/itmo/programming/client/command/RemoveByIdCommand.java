package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.responses.Response;

/**
 * Команда - remove_by_id.
 * Действие - удалить по id.
 */
public class RemoveByIdCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     *
     * @param client client.
     */
    public RemoveByIdCommand(ConsoleManager console, Client client) {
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
            console.printErr("Команда не принимает аргументы");
            return 1;
        }

        try {
            final long id = Integer.parseInt(args[0]);
            final Response response = client.sendCommand("remove_by_id",
                    (String.valueOf(id)), null);
            if (response == null) {
                console.printErr("Сервер недоступен");
                return 1;
            }

            if (response.isSuccess()) {
                console.println("Элемент по индексу " + id + " успешно удален!");
                return 0;
            } else {
                console.println("Элемент с индексом " + id + " не найден");
                return 0;
            }
        } catch (NumberFormatException e) {
            console.printErr("Неверный формат");
            return 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            console.printErr("В коллекции нет ни одного элемента");
            return 1;
        }
    }

    @Override
    public String toString() {
        return " -> Удалить элемент из коллекции по его id";
    }
}
