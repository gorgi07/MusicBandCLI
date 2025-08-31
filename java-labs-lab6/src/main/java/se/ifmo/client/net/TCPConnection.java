package se.ifmo.client.net;

import se.ifmo.client.net.exception.SingleUseException;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

/**
 * Connection which based on {@code TCP} protocol.
 * <p>
 * Creates connection as it constructed.
 * Must be used as disposable channel: one time send and one time wait for response.
 * </p>
 */
public class TCPConnection implements Connection {
    private final Socket socket;
    private boolean sent = false;
    private boolean got = false;

    /**
     * Constructs connection instance and connects to specified host.
     *
     * @param addr the address of the host.
     * @throws IOException if an I/O error occurred.
     */
    public TCPConnection(InetSocketAddress addr) throws IOException {
        socket = new Socket();

        socket.connect(addr);
    }

    public boolean isConnected() {
        return socket.isConnected();
    }

    @Override
    public void send(byte[] data) throws IOException, SingleUseException {
        if (sent) {
            throw new SingleUseException("You can send data only once");
        }
        OutputStream os = socket.getOutputStream();
        os.write(data);
        sent = true;
    }

    @Override
    public byte[] get() throws IOException, SingleUseException {
        if (got) {
            throw new SingleUseException("You can get data only once");
        }

        InputStream inputStream = socket.getInputStream();
        byte[] data = inputStream.readAllBytes();
        got = true;
        return data;
    }

    @Override
    public void close() throws IOException {
        socket.close();
    }
}
