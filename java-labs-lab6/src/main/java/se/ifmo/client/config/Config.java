package se.ifmo.client.config;

import lombok.Getter;

import java.net.InetSocketAddress;

@Getter
public class Config {
    private InetSocketAddress hostAddress;

    /**
     * Constructs new instance of {@code Config} with provided args;
     */
    public Config(String[] args) throws IllegalArgumentException {
        parseArgs(args);
    }

    private void parseArgs(String[] args) throws IllegalArgumentException {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("No arguments given");
        }
        if (args.length < 2) {
            throw new IllegalArgumentException("Must provide at least two arguments");
        }

        try {
            hostAddress = new InetSocketAddress(args[0], Integer.parseInt(args[1]));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid host port");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid host");
        }
    }
}
