package itmo.programming.server.managment;


import itmo.programming.network.requests.CommandName;
import itmo.programming.network.requests.Request;
import itmo.programming.server.command.BaseCommand;
import itmo.programming.server.command.client.ServerCommandFactory;
import itmo.programming.server.utils.ServerLogger;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.InputStreamReader;

/**
 * Поток для чтения команд из консоли сервера.
 */
public class ConsoleReaderThread extends Thread {

    /**
     * Конструктор потока.
     */
    @Override
    public void run() {
        final ServerCommandFactory factory = new ServerCommandFactory();

        try {
            final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

            while (true) {
                String line = reader.readLine();
                if (line != null) {
                    line = line.trim().toUpperCase();
                    final BaseCommand baseCommand
                            = factory.getServerCommand(CommandName.valueOf(line));
                    if (baseCommand != null) {
                        baseCommand.execute(new Request(CommandName.valueOf(line), null));
                    } else {
                        ServerLogger.logInfo("Команда,которую ввели не поддерживается сервером");
                    }

                }
            }

        } catch (java.io.IOException e) {
            if (e instanceof EOFException) {
                ServerLogger.logError("Ввод завершен (Ctrl+D)", e);
            } else if (e.getMessage().contains("Stream closed")) {
                ServerLogger.logError("Ввод прерван (Ctrl+C)", e);
            } else {
                ServerLogger.logError("Ошибка ввода", e);
            }
            factory.getServerCommand(CommandName.EXIT).execute(new Request(CommandName.EXIT, null));
        } catch (java.lang.NullPointerException g) {
            ServerLogger.logError("Сервер остановлен", g);
            factory.getServerCommand(CommandName.EXIT).execute(new Request(CommandName.EXIT, null));

        } finally {
            ServerLogger.logError("Сервер остановлен");
            factory.getServerCommand(CommandName.EXIT).execute(new Request(CommandName.EXIT, null));

        }
    }
}
