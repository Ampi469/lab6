package itmo.programming.client.manager;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Class for implementing interactive mode.
 */
public class RuntimeManager {
    private final CommandManager commandManager;
    private final ConsoleManager consoleManager;

    /**
     * Constructor.
     *
     * @param commandManager commandManager.
     *
     * @param consoleManager consoleManager.
     */
    public RuntimeManager(CommandManager commandManager,
                          ConsoleManager consoleManager) {
        this.commandManager = commandManager;

        this.consoleManager = consoleManager;
    }

    /**
     * Method implementing interactive mode.
     */
    public void interactiveMode() {

        final Scanner scanner = ScannerManager.getScanner();
        consoleManager.println("Напишите help, если не знаете написание команд"
                + " (либо если не знаете что вообще написать)");

        while (true) {
            try {
                final String[] userCommand = scanner.nextLine().trim().split(" ");
                if ("exit".equalsIgnoreCase(userCommand[0])) {
                    commandManager.executeCommand(userCommand[0].toLowerCase(),
                            Arrays.copyOfRange(userCommand, 1, userCommand.length));
                    System.exit(0);
                } else {
                    commandManager.executeCommand(userCommand[0].toLowerCase(),
                            Arrays.copyOfRange(userCommand, 1, userCommand.length));
                }
            } catch (NoSuchElementException e) {
                System.exit(0);
            }
        }

    }
}
