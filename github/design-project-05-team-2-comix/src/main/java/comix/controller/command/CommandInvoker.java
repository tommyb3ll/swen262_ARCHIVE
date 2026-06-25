package comix.controller.command;

import java.util.Map;
import java.util.HashMap;

public class CommandInvoker {

    private Map<String, Command> commands;

    /**
     * Initializes the CommandInvoker with an empty command map. 
     * This allows for dynamic registration of commands at runtime.
     */
    public CommandInvoker() {
        this.commands = new HashMap<String, Command>();
    }

    /**
     * Registers a command with a specific name. This method allows adding new commands to the invoker,
     * enabling the system to be extensible without modifying existing code. 
     * The command can then be executed by calling the execute method with the corresponding name.
     */
    public void register(String name, Command command) {
        commands.put(name, command);
    }

    /**
     * executes the command associated with the given name. If the command exists, it calls its execute method;
     * otherwise, it prints an error message indicating that the command is unknown.
     */
    public void execute(String name) {
        Command command = commands.get(name);
        if (command != null) {
            command.execute();
        } else {
            System.out.println("Unknown command: " + name);
        }
    }
}