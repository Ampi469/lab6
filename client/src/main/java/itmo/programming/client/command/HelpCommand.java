package itmo.programming.client.command;

import itmo.programming.client.Client;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.network.requests.CommandName;
import itmo.programming.network.responses.Response;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Команда - help.
 * Действие - вывести первый элемент в коллекции.
 */
public class HelpCommand implements BaseCommand {
    ConsoleManager console;
    Client client;

    /**
     * Constructor.
     *
     * @param console console.
     * @param client  client.
     */
    public HelpCommand(ConsoleManager console, Client client) {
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

        console.println("Все доступные команды:");
        final Response response = client.sendCommand("help", null, null);
        if (response.isSuccess() && response.getData() instanceof Map) {
            final Map<?, ?> rawMap = (Map<?, ?>) response.getData();

            if (rawMap.isEmpty()) {
                console.printErr("Список команд пуст");
                return 1;
            }

            // Проверяем и приводим типы вручную
            final Map<CommandName, String> commands = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : rawMap.entrySet()) {
                if (entry.getKey() instanceof CommandName && entry.getValue() instanceof String) {
                    commands.put((CommandName) entry.getKey(), (String) entry.getValue());
                }
            }

            if (commands.isEmpty()) {
                console.printErr("Неверный формат данных команд");
                return 1;
            }

            commands.forEach((name, description) -> {
                console.println(name.toString().toLowerCase() + " " + description);
            });

            return 0;
        } else {
            console.printErr("Произошла ошибка при получении команд "
                    + response.getStatus().toString());
            return 1;
        }


    }

    @Override
    public String toString() {
        return " -> Вывести все доступные команды";
    }
}
