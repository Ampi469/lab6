package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.responses.Response;

/**
 * Команда - find_by_id.
 * Действие - найти элемент по id.
 */
public class FindByIdCommand implements BaseCommand {
    private final ConsoleManager console;
    private final Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public FindByIdCommand(ConsoleManager console, Client client) {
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
            final Response response = client.sendCommand("FIND_BY_ID", String.valueOf(id), null);
            if (!response.isSuccess()) {
                console.println("Элемента с таким индексом не существует!");
                return 1;
            } else {
                console.println(response.getData().toString());
                return 0;
            }
        } catch (NumberFormatException e) {
            console.printErr("Аргумент должен быть числом!");
            return 1;
        } catch (NullPointerException e) {
            console.printErr("Соединение с сервером не установлено!");
            return 1;
        }

    }

    @Override
    public String toString() {
        return "id -> поиск элемента коллекции по id";
    }
}
