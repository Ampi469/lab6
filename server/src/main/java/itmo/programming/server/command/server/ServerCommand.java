package itmo.programming.server.command.server;

import itmo.programming.server.command.BaseCommand;

/**
 * Абстрактный класс команд, исполняемых на сервере.
 */
public abstract class ServerCommand implements BaseCommand {
    protected String name;

    /**
     * Получить имя команды.
     *
     * @return имя команды.
     */
    public String getName() {
        return name;
    }
}
