package se.ifmo.client.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;

/**
 * Command that exits from program.
 */
public class Exit extends Command {
    public Exit() {
        super("exit", "Exit from program without saving collection", "exit");
    }


    /**
     * {@inheritDoc}
     * <p>
     * Exit from program.
     */
    @Override
    public Callback run(Request.Body body) {
        System.exit(0);
        return null;
    }
}
