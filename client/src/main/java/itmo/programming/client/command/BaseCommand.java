package itmo.programming.client.command;

/**
 * Интерфейс обычной команды.
 */
public interface BaseCommand {

    /**
     * Исполнение.
     *
     * @param args args.
     */
    int execute(String[] args);
}
