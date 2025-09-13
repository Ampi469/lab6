package itmo.programming.client.manager;

import itmo.programming.client.Client;
import itmo.programming.client.command.AddCommand;
import itmo.programming.client.command.BaseCommand;
import itmo.programming.client.command.ClearCommand;
import itmo.programming.client.command.ExecuteScriptCommand;
import itmo.programming.client.command.ExitCommand;
import itmo.programming.client.command.FindByIdCommand;
import itmo.programming.client.command.FirstCommand;
import itmo.programming.client.command.HelpCommand;
import itmo.programming.client.command.InfoCommand;
import itmo.programming.client.command.MaxByPersonCommand;
import itmo.programming.client.command.MinByCoordinateCommand;
import itmo.programming.client.command.PrintFieldDescendingTypeCommand;
import itmo.programming.client.command.RemoveByIdCommand;
import itmo.programming.client.command.RemoveGreaterCommand;
import itmo.programming.client.command.RemoveLowerCommand;
import itmo.programming.client.command.ShowCommand;
import itmo.programming.client.command.UpdateIdCommand;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Класс для работы с командами.
 */
public class CommandManager {

    // Статические поля должны быть в начале класса
    public static final String jsonPath = System.getenv("JSON_PATH");
    public static final String envPath = System.getenv("JAVA_PATH");

    // Нестатические поля далее
    private final HashMap<String, BaseCommand> commands = new HashMap<>();
    private final ConsoleManager consoleManager;
    private ArrayList<String> usedCommands = new ArrayList<>();

    // Конструкторы идут после полей

    /**
     * Конструктор.
     *
     * @param consoleManager consoleManager.
     */
    public CommandManager(ConsoleManager consoleManager) {
        this.consoleManager = consoleManager;

    }

    // Методы класса

    /**
     * Геттер для jsonPath.
     */
    public static String getPath() {
        return jsonPath;
    }

    /**
     * Все доступные команды.
     *
     * @param fileManager fileManager
     * @param console console.
     * @param commandManager commandManager.
     * @param client client.
     */
    public void commands(ConsoleManager console, FileManager fileManager,
                         CommandManager commandManager, Client client) {
        commandManager.addCommand("help",
                new HelpCommand(console, client));
        commandManager.addCommand("info",
                new InfoCommand(console, client));
        commandManager.addCommand("show",
                new ShowCommand(console, client));
        commandManager.addCommand("add",
                new AddCommand(console, client));
        commandManager.addCommand("update",
                new UpdateIdCommand(console, client));
        commandManager.addCommand("remove_by_id",
                new RemoveByIdCommand(console, client));
        commandManager.addCommand("clear",
                new ClearCommand(console, client));
        commandManager.addCommand("execute_script",
                new ExecuteScriptCommand(console, commandManager, fileManager));
        commandManager.addCommand("exit",
                new ExitCommand(console));
        commandManager.addCommand("first_element",
                new FirstCommand(console, client));
        commandManager.addCommand("max_person",
                new MaxByPersonCommand(console, client));
        commandManager.addCommand("min_coordinates",
                new MinByCoordinateCommand(console, client));
        commandManager.addCommand("order_type",
                new PrintFieldDescendingTypeCommand(console, client));
        commandManager.addCommand("remove_lower",
                new RemoveLowerCommand(console, client));
        commandManager.addCommand("remove_greater",
                new RemoveGreaterCommand(console, client));
        commandManager.addCommand("find_by_id", new FindByIdCommand(console, client));

        new RuntimeManager(commandManager, console).interactiveMode();
    }

    /**
     * Получить список использованных команд.
     */
    public ArrayList<String> getUsedCommands() {
        return usedCommands;
    }

    /**
     * Изменить список использованных команд.
     *
     * @param usedCommands использованные команды
     */
    public void setUsedCommands(ArrayList<String> usedCommands) {
        this.usedCommands = usedCommands;
    }

    /**
     * Добавить команду в Hash-словарь с командами.
     *
     * @param commandName commandName.
     * @param command     command.
     */
    public void addCommand(String commandName, BaseCommand command) {
        commands.put(commandName, command);
    }

    /**
     * Исполнение команды и ее результат.
     *
     * @param commandName commandName.
     * @param args        args.
     */
    public int executeCommand(String commandName, String[] args) {
        final BaseCommand command = commands.get(commandName);
        if (command != null) {
            final int response = command.execute(args);
            final ArrayList<String> usedCommands = getUsedCommands();
            usedCommands.add(commandName);
            setUsedCommands(usedCommands);
            return response;
        }
        consoleManager.println("Такой команды не существует!");
        return 0;
    }

    /**
     * Получить словарь с командами.
     */
    public HashMap<String, BaseCommand> getCommands() {
        return this.commands;
    }
}
