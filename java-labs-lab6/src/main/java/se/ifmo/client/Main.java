package se.ifmo.client;

import se.ifmo.client.command.ExecuteScript;
import se.ifmo.client.command.Exit;
import se.ifmo.client.command.Help;
import se.ifmo.client.command.History;
import se.ifmo.client.config.Config;
import se.ifmo.client.io.CLI;
import se.ifmo.client.io.console.Console;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.common.command.api.Meta;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            run(args);
        } catch (IllegalArgumentException e) {
            new Console().write(e.getMessage());
            System.exit(1);
        }
    }

    private static void run(String[] args) {
        Console console = new Console();
        if (args == null || args.length == 0) {
            console.writeln("Address was not specified, trying to connect to localhost:8080.");
            Router.setConfig(new Config(new String[]{"localhost", "8080"}));
        } else {
            try {
                Router.setConfig(new Config(args));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid combination of address and port");
            }
        }

        console.writeln("Лабораторная работа №6 Ерохин Егор Вариант 9991");
        console.writeln("Для просмотра команд введите help");
        init();
        new CLI().run();
    }

    private static void init() {
        CommandRegistry registry = CommandRegistry.getInstance();

        @SuppressWarnings("unchecked")
        List<Meta> metas = (List<Meta>) Router.getInstance().route(new Request(
                "get_meta",
                new Request.Body(new ArrayList<>(), new String[]{})
        )).collection();

        registry.fillMeta(metas);

        registry.registerCommand(new ExecuteScript());
        registry.registerCommand(new Exit());
        registry.registerCommand(new History());
        registry.registerCommand(new Help());
    }
}
