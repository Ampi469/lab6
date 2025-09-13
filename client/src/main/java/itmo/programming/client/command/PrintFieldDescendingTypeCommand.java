package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.responses.Response;
import itmo.programming.network.responses.ResponseStatus;
import java.util.List;

/**
 * Команда - order_type.
 * Действие - Вывести значения поля type всех элементов в порядке убывания.
 */
public class PrintFieldDescendingTypeCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console    console.
     * @param client client.
     */
    public PrintFieldDescendingTypeCommand(ConsoleManager console,
                                           Client client) {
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
            console.printErr("Команда не принимает аргументов");
            return 1;
        }
        final Response response = client.sendCommand("order_type", null, null);
        if (response == null) {
            console.printErr("Сервер недоступен");
            return 1;
        }

        if (response.isSuccess()) {
            if (response.getData() instanceof List) {
                for (Object type : response.getDataAs(List.class)) {
                    console.println(type + " ");
                }
                return 0;
            } else {
                console.printErr("Ошибка ответа от сервера");
                return 1;
            }

        } else if (response.getStatus() == ResponseStatus.NO_CONTENT) {
            console.println("Коллекция пуста");
            return 0;

        } else {
            console.printErr(response.getStatus().toString());
            return 1;
        }
    }

    @Override
    public String toString() {
        return " -> Вывести значения поля type всех элементов в порядке убывания";
    }
}
