package se.ifmo.client.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.common.command.api.Meta;

import java.util.Map;

/**
 * Command that used for retrieving all command information.
 */
public class Help extends Command {
    public Help() {
        super("help", "Shows information about all commands", "help");
    }

    /**
     * {@inheritDoc}
     * <p>
     * Outputs all command name, description and usages.
     */
    @Override
    public Callback run(Request.Body body) {
        Map<String, Meta.Body> metas = CommandRegistry.getInstance().getMetas();
        StringBuilder sb = new StringBuilder();
        for (String commandName : metas.keySet()) {
            Meta.Body b = metas.get(commandName);
            if (b.isUtil()) continue;
            sb.append(commandName).append(":\n")
                    .append('\t').append(b.description()).append('\n')
                    .append("\tExample: ").append(b.example()).append('\n');
        }

        return new Callback(sb.toString());
    }
}
