package itmo.programming;


import itmo.programming.client.Client;
import itmo.programming.client.manager.CommandManager;
import itmo.programming.client.manager.ConsoleManager;
import itmo.programming.client.manager.FileManager;
import java.io.IOException;


/**
 * Class main.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        final ConsoleManager console = new ConsoleManager();
        final Client client = new Client("localhost", 54325);
        final CommandManager commandManager = new CommandManager(console);
        final FileManager fileManager = new FileManager();
        commandManager.commands(console, fileManager, commandManager, client);

    }
}
