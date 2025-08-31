package se.ifmo.client.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;

import java.util.ArrayList;
import java.util.List;

/**
 * Command that used for storing and retrieving last 7 executed commands.
 */
public class History extends Command {
    private static final int historySize = 7;
    private static List<String> history = new ArrayList<>();

    public History() {
        super("history", "Shows last 7 executed commands", "history");
    }

    /**
     * Add name of a command that was executed.
     *
     * @param commandName the name of a command.
     */
    public static void addCommand(String commandName) {
        if (commandName == null) {
            return;
        }

        history.add(commandName);

        if (history.size() > historySize * 3) {
            history = history.subList(history.size() - historySize, history.size());
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieve last 7 command names that was executed.
     */
    @Override
    public Callback run(Request.Body body) {
        List<String> last7;
        if (history.size() >= historySize) {
            last7 = history.subList(history.size() - historySize, history.size());
        } else {
            last7 = history;
        }

        return new Callback(String.join("\n", last7));
    }
}
