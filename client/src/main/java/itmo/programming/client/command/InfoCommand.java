package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.model.Ticket;
import itmo.programming.network.responses.CollectionInfo;
import itmo.programming.network.responses.Response;

/**
 * Команда - info.
 * Действие - вывести первый элемент в коллекции.
 */
public class InfoCommand implements BaseCommand {
    ConsoleManager console;
    Client client;


    /**
     * Constructor.
     *
     * @param console condole.
     * @param client  client.
     */
    public InfoCommand(ConsoleManager console, Client client) {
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
        final Response response = client.sendCommand("info", null, null);
        if (response == null) {
            console.printErr("Ответ от сервера не получен");
            return 1;
        }
        if (response.isSuccess()) {
            final CollectionInfo info = response.getDataAs(CollectionInfo.class);

            if (info != null) {
                console.println("Дата инициализации коллекции - " + info.getInitTime());
                console.println("Тип коллекции - " + info.getCollectionType());
                console.println("Размер коллекции - " + info.getSize());
                if (info.getSize() == 0) {
                    return 0;
                }
                console.print("Элементы коллекции: \n");

                for (Ticket ticket : info.getCollection()) {
                    console.println(ticket.toString());
                }
                return 0;
            } else {
                console.printErr("Неверный формат данных от сервера");
                return 1;
            }
        } else {
            console.printErr(response.getMessage());
            return 1;
        }
    }

    @Override
    public String toString() {
        return " -> вывести в стандартный поток вывода информацию о коллекции "
                + "(тип, дата инициализации, количество элементов и т.д.)";
    }
}
