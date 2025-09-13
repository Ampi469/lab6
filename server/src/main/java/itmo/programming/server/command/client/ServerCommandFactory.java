package itmo.programming.server.command.client;

import itmo.programming.network.requests.CommandName;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.command.server.ExitCommand;
import itmo.programming.server.command.server.SaveCommand;
import itmo.programming.server.manager.CollectionManager;
import itmo.programming.server.manager.FileManager;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Фабрика для создания серверных команд.
 * Реализует паттерн Factory Method.
 */
public class ServerCommandFactory {
    private static final Map<CommandName, BaseCommand> clientCommands
            = new EnumMap<>(CommandName.class);
    private static final Map<CommandName, BaseCommand> serverCommands
            = new EnumMap<>(CommandName.class);

    /**
     * Пустой конструктор.
     */

    public ServerCommandFactory() {
    }
    /**
     * Конструктор.
     *
     * @param collectionManager менеджер коллекции.
     * @param serverCommandFactory фабрика серверных команд.
     * @param fileManager менеджер файлов.
     */

    public ServerCommandFactory(CollectionManager collectionManager,
                                ServerCommandFactory serverCommandFactory,
                                FileManager fileManager) {
        registerClientCommands(collectionManager, serverCommandFactory);
        registerServerCommands(collectionManager, serverCommandFactory, fileManager);
    }

    /**
     * Регистрирует серверные команды в мапу.
     */

    private void registerServerCommands(CollectionManager collectionManager,
                                        ServerCommandFactory serverCommandFactory,
                                        FileManager fileManager) {
        serverCommands.put(CommandName.SAVE, new SaveCommand(fileManager));
        serverCommands.put(CommandName.EXIT, new ExitCommand(fileManager));
        serverCommands.put(CommandName.HELP,
                new itmo.programming.server.command.server.HelpCommand(serverCommandFactory));

    }

    /**
     * Регистрирует клиентские команды в мапу.
     */

    private void registerClientCommands(CollectionManager collectionManager,
                                        ServerCommandFactory serverCommandFactory) {
        clientCommands.put(CommandName.ADD, new AddCommand(collectionManager));
        clientCommands.put(CommandName.HELP,
                new HelpCommand(serverCommandFactory));
        clientCommands.put(CommandName.INFO,
                new InfoCommand(collectionManager));
        clientCommands.put(CommandName.SHOW,
                new ShowCommand(collectionManager));
        clientCommands.put(CommandName.CLEAR,
                new ClearCommand(collectionManager));
        clientCommands.put(CommandName.UPDATE,
                new UpdateIdCommand(collectionManager));
        clientCommands.put(CommandName.FIRST_ELEMENT,
                new FirstCommand(collectionManager));
        clientCommands.put(CommandName.MAX_PERSON,
                new MaxByPersonCommand(collectionManager));
        clientCommands.put(CommandName.MIN_COORDINATES,
                new MinByCoordinateCommand(collectionManager));
        clientCommands.put(CommandName.ORDER_TYPE,
                new PrintFieldDescendingTypeCommand(collectionManager));
        clientCommands.put(CommandName.REMOVE_BY_ID,
                new RemoveByIdCommand(collectionManager));
        clientCommands.put(CommandName.REMOVE_LOWER,
                new RemoveLowerCommand(collectionManager));
        clientCommands.put(CommandName.REMOVE_GREATER,
                new RemoveGreaterCommand(collectionManager));
        clientCommands.put(CommandName.FIND_BY_ID,
                new FindByIdCommand(collectionManager));
        clientCommands.put(CommandName.EXIT,
                new itmo.programming.server.command.client.ExitCommand());
        clientCommands.put(CommandName.EXECUTE_SCRIPT,
                new ExecuteScriptCommand());
    }

    /**
     * Возвращает map всех доступных команд с их описаниями.
     *
     * @return Map где ключ - имя команды, значение - описание
     */
    public Map<CommandName, String> getAllClientCommandsWithDescriptions() {
        return clientCommands.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().toString(),
                        (oldValue, newValue) -> oldValue, // merge function для дубликатов
                        LinkedHashMap::new
                ));
    }

    /**
     * Возвращает map всех доступных команд с их описаниями.
     *
     * @return Map где ключ - имя команды, значение - описание
     */
    public Map<CommandName, String> getAllServerCommandsWithDescriptions() {
        final Map<CommandName, String> resultServerCommands = new LinkedHashMap<>();

        for (Map.Entry<CommandName, BaseCommand> entry : serverCommands.entrySet()) {
            final CommandName commandName = entry.getKey();
            final BaseCommand command = entry.getValue();
            final String description = command.toString();
            resultServerCommands.put(commandName, description);
        }

        return resultServerCommands;
    }


    /**
     * Возвращает команду по имени.
     */
    public BaseCommand getClientCommand(CommandName commandName) {
        return clientCommands.get(commandName);
    }

    /**
     * Возвращает серверную команду по имени.
     */
    public BaseCommand getServerCommand(CommandName commandName) {
        return serverCommands.get(commandName);
    }

    /**
     * Проверяет существование команды.
     */
    public boolean hasClientCommand(CommandName commandName) {
        return clientCommands.containsKey(commandName);
    }
}
