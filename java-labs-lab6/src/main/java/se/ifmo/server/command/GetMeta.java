package se.ifmo.server.command;

import se.ifmo.common.api.Callback;
import se.ifmo.common.api.Request;
import se.ifmo.common.command.Command;
import se.ifmo.common.command.CommandRegistry;
import se.ifmo.common.command.api.Meta;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility command that used for getting meta information from server.
 */
public class GetMeta extends Command {
    public GetMeta() {
        super("get_meta", "Returns meta info about server side commands available for client", "get_meta", true);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Retrieve all meta information from server commands.
     */
    @Override
    public Callback run(Request.Body body) {
        List<Meta> metas = new ArrayList<>();
        for (Command command : CommandRegistry.getInstance().getCommands().values()) {
            metas.add(new Meta(command.getName(), new Meta.Body(command)));
        }
        return new Callback(metas);
    }
}
