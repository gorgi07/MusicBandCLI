package se.ifmo.server.net.listener;

import ch.qos.logback.classic.Logger;
import io.vertx.core.impl.SerializableUtils;
import org.slf4j.LoggerFactory;
import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.server.Router;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Set;

/**
 * TCP implementation of {@link Listener}.
 * <p>
 * Handles disposable connections from clients which uses {@link se.ifmo.client.net.TCPConnection}.
 * </p>
 */
public class TCPListener implements Listener {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(TCPListener.class.getSimpleName());
    private ServerSocketChannel serverSocketChannel;
    private Selector selector;

    /**
     * Bind socket channel to provided port and listen all coming connections.
     *
     * @param port the port on which this server will listen connections.
     */
    @Override
    public void listen(int port) {
        try {
            selector = Selector.open();

            serverSocketChannel = ServerSocketChannel.open();
            serverSocketChannel.bind(new InetSocketAddress(port));
            serverSocketChannel.configureBlocking(false);
            serverSocketChannel.register(selector, SelectionKey.OP_ACCEPT);

            run();
        } catch (IOException e) {
            logger.error("Server listener error: {}", e.getMessage());
        }
    }

    private void run() {
        logger.info("Listening on port {}", serverSocketChannel.socket().getLocalPort());
        while (true) {
            try {
                select();
            } catch (IOException e) {
                logger.warn("Selection error: {}", e.getMessage());
            }
        }
    }

    private void select() throws IOException {
        int selected = selector.select(100);

        if (selected > 0) {
            Set<SelectionKey> keys = selector.selectedKeys();
            try {
                handleSelection(keys);
            } finally {
                selector.selectedKeys().clear();
            }
        }
    }

    private void handleSelection(Set<SelectionKey> keys) throws IOException {
        for (SelectionKey key : keys) {
            if (key.isAcceptable()) {
                handleAccept();
            }
            if (key.isReadable()) {
                handleRead(key);
            }
            if (key.isWritable()) {
                handleWrite(key);
            }
        }
    }

    private void handleAccept() throws IOException {
        SocketChannel client = serverSocketChannel.accept();
        if (client == null) {
            throw new IOException("Connection accept failed.");
        }
        client.configureBlocking(false);
        client.register(selector, SelectionKey.OP_READ);
        logger.info("Accepted connection from {}", client.getRemoteAddress());
    }

    private void handleRead(SelectionKey key) throws IOException {
        SocketChannel client = (SocketChannel) key.channel();

        ByteBuffer buffer = ByteBuffer.allocate(8192);

        client.read(buffer);
        buffer.flip();
        byte[] data = new byte[buffer.limit()];
        buffer.get(data);
        Request req = (Request) SerializableUtils.fromBytes(data, ObjectInputStream::new);
        key.attach(req);
        key.interestOps(SelectionKey.OP_WRITE);

        logger.info("Received request {} from {}", req, client.getRemoteAddress());
    }

    private void handleWrite(SelectionKey key) throws IOException {
        SocketChannel client = (SocketChannel) key.channel();

        Request req = (Request) key.attachment();
        Callback callback = Router.getInstance().route(req);
        byte[] data = SerializableUtils.toBytes(callback);

        client.write(ByteBuffer.wrap(data));

        logger.info("Wrote callback from request {} to {}", req, client.getRemoteAddress());
        client.close();
    }

    @Override
    public void close() throws IOException {
        selector.close();
        serverSocketChannel.close();
    }
}
