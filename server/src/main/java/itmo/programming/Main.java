package itmo.programming;


import itmo.programming.server.network.Server;
import java.io.IOException;

/**
 * Запуск.
 */
public class Main {

    /**
     * Main.
     *
     * @param args args
     *
     * @throws Exception IOException
     */
    public static void main(String[] args) throws IOException {
        final int port = 54325;
        final Server server = new Server(port);
        server.start();

    }
}
