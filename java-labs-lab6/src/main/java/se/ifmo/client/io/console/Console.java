package se.ifmo.client.io.console;

import lombok.Getter;
import lombok.Setter;
import se.ifmo.common.io.interfaces.StringHandler;

import java.io.*;

/**
 * Console which uses {@code STDIN} and {@code STDOUT} as its I/O endpoints.
 */
@Getter
@Setter
public class Console implements StringHandler {
    private BufferedReader in;
    private BufferedWriter out;

    public Console() {
        in = new BufferedReader(new InputStreamReader(System.in));
        out = new BufferedWriter(new OutputStreamWriter(System.out));
    }

    /**
     * {@inheritDoc}
     *
     * Reads until EOF encountered.
     */
    @Override
    public String read() {
        StringBuilder data = new StringBuilder();
        int nextChar;
        try {
            while ((nextChar = in.read()) != -1) {
                data.append((char) nextChar);
            }
            String content = data.toString();
            return content.isEmpty() ? null : content;
        } catch (IOException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    @Override
    public String readln() {
        try {
            return in.readLine();
        } catch (IOException e) {
            return "";
        }
    }

    @Override
    public void write(String s) {
        try {
            out.write(s);
            out.flush();
        } catch (IOException ignored) {
        }
    }

    @Override
    public boolean ready() {
        try {
            return in.ready();
        } catch (IOException e) {
            return false;
        }
    }
}
