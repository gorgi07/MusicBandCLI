package se.ifmo.server.net;

import ch.qos.logback.classic.Logger;
import org.slf4j.LoggerFactory;
import se.ifmo.server.collection.CollectionManager;
import se.ifmo.server.net.listener.Listener;
import se.ifmo.server.net.listener.TCPListener;

import java.util.Scanner;

public class Server implements Runnable {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(Server.class.getSimpleName());
    private final int port;

    public Server(int port) {
        this.port = port;
    }

    @Override
    public void run() {
        new Thread(this::handleInput).start();
        runListener(new TCPListener());
    }

    private void runListener(Listener listener) {
        try (listener) {
            listener.listen(port);
        } catch (Exception e) {
            logger.info("Server shutdown: {}", e.getMessage());
            System.exit(1);
        }
    }

    private void handleInput() {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.equals("exit")) {
                CollectionManager.getInstance().save();
                logger.info("Exit command");
                System.exit(0);
            }
            if (line.equals("save")) {
                CollectionManager.getInstance().save();
                logger.info("Collection was saved");
            }
        }
    }
}
