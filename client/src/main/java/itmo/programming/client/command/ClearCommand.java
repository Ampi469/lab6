package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;

/**
 * Команда - clear.
 * Действие - очистка коллекции.
 */
public class ClearCommand implements BaseCommand {

    ConsoleManager console;
    Client client;

    /**
     * Конструктор.
     *
     * @param console console.
     *
     * @param client client.
     */
    public ClearCommand(ConsoleManager console, Client client) {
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
        final Response response = client.sendCommand("clear", null, null);
        if (response.isSuccess()) {
            console.println("Коллекция очищена!");
            return 0;
        } else if (response.getStatus() == ResponseStatus.NO_CONTENT) {
            console.println("Коллекция итак пуста!");
            return 0;
        } else {
            console.println("Произошла ошибка коллекция не была очищена. Ошибка "
                    + response.getStatus().toString());
            return 1;
        }


    }

    @Override
    public String toString() {
        return "-> чистить коллекцию";
    }
}
