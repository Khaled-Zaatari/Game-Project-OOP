package commands;

import game.Game;

import java.util.List;

public class HelpCommand extends Command {

	public HelpCommand() {
		super("help", "help : list the available commands.");
	}

	@Override
	public boolean execute(Game g, List<String> args) {
        System.out.println("Available commands:");
        for (String commandName : g.getHero().getCommands()) {
            Command c = g.getCommands().get(commandName);
            if (c != null) {
                System.out.println("  " + c.getDescription());
            }
        }
        return true;
    }
}