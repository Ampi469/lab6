package itmo.programming.network.requests;

import java.io.Serializable;

/**
 * Универсальный класс-контейнер для передачи запросов от клиента к серверу.
 * Инкапсулирует всю информацию, необходимую для выполнения команды: имя команды,
 * строковый аргумент и optional-объект данных.
 *
 * @implSpec Все реализации должны гарантировать сериализуемость объекта
 * @see Serializable
 * @see CommandName
 */
public class Request implements Serializable {
    /**
     * Имя команды для выполнения. Не может быть null.
     */
    private final CommandName commandName;

    /**
     * Строковый аргумент команды. Может быть null для команд, не требующих аргументов.
     */
    private final String commandArgument;

    /**
     * Объект данных, связанный с командой. Может быть null для команд, не требующих объектов.
     * Для команд INSERT, UPDATE, REPLACE_IF_GREATER, REPLACE_IF_LOWER содержит объект Ticket.
     */
    private final Serializable commandObject;

    /**
     * Конструктор для команд, не требующих передачи объекта данных.
     *
     * @param commandName     имя команды для выполнения, не может быть null
     * @param commandArgument строковый аргумент команды, может быть null если не требуется
     * @throws IllegalArgumentException если commandName is null
     * @see CommandName
     */
    public Request(CommandName commandName, String commandArgument) {
        if (commandName == null) {
            throw new IllegalArgumentException("Command name cannot be null");
        }
        this.commandName = commandName;
        this.commandArgument = commandArgument;
        this.commandObject = null;
    }

    /**
     * Конструктор для команд, требующих передачи объекта данных.
     *
     * @param commandName     имя команды для выполнения, не может быть null
     * @param commandArgument строковый аргумент команды, может быть null если не требуется
     * @param commandObject   объект данных, связанный с командой, должен реализовывать Serializable
     * @throws IllegalArgumentException если commandName is null
     * @see CommandName
     * @see Serializable
     */
    public Request(CommandName commandName, String commandArgument, Serializable commandObject) {
        if (commandName == null) {
            throw new IllegalArgumentException("Command name cannot be null");
        }
        this.commandName = commandName;
        this.commandArgument = commandArgument;
        this.commandObject = commandObject;
    }

    /**
     * Возвращает имя команды для выполнения.
     *
     * @return имя команды, никогда не null
     */
    public CommandName getCommandName() {
        return commandName;
    }

    /**
     * Возвращает строковый аргумент команды.
     *
     * @return строковый аргумент или null если аргумент не был указан
     */
    public String getCommandArgument() {
        return commandArgument;
    }

    /**
     * Возвращает объект данных, связанный с командой.
     *
     * @return объект данных или null если объект не требуется для данной команды
     */
    public Object getCommandObject() {
        return commandObject;
    }

    /**
     * Проверяет, содержит ли запрос непустой строковый аргумент.
     *
     * @return true если commandArgument не null и не пустая строка, иначе false
     */
    public boolean hasArgument() {
        return commandArgument != null && !commandArgument.isEmpty();
    }

    /**
     * Проверяет, содержит ли запрос объект данных.
     *
     * @return true если commandObject не null, иначе false
     */
    public boolean hasObject() {
        return commandObject != null;
    }

    /**
     * Возвращает строковое представление запроса.
     * Формат: "Request{commandName='NAME', commandArgument='ARG', commandObject=OBJECT}"
     *
     * @return строковое представление объекта Request
     */
    @Override
    public String toString() {
        return "Request{"
                + "commandName='" + commandName + '\''
                + ", commandArgument='" + commandArgument + '\''
                + ", commandObject=" + commandObject
                + '}';
    }
}
