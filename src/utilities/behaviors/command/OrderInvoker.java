package src.utilities.behaviors.command;

import java.util.ArrayList;
import java.util.List;

public class OrderInvoker {
    private final List<OrderCommand> queue = new ArrayList<>();

    public void addCommand(OrderCommand command) {
        queue.add(command);
    }

    public void runAll() {
        for (OrderCommand c : queue) {
            c.execute();
        }
        queue.clear();
    }
}

