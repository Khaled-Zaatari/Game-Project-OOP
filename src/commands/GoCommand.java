package commands;

import characters.Hero;
import game.Game;
import world.CodeExit;
import world.Exit;

import java.util.List;

public class GoCommand extends Command {

	public GoCommand() {
		super("go", "Move to another location.");
	}

	@Override 
	public boolean execute(Game g, List<String> args) {
        if (args.isEmpty()) {
            System.out.println("Go where?");
            return false;
        }
        Hero hero = g.getHero();
        String destination = args.get(0);
        if (hero.getLocation().getExit(destination) == null) {
            System.out.println("You can't go there.");
            return false;
        }
		Exit exit = hero.getLocation().getExit(destination);
		if (exit instanceof CodeExit && args.size() > 1) {
			((CodeExit) exit).tryCode(args.get(1));
		}
        if (hero.go(destination)) {
            System.out.println(hero.getLocation().describe());
            return true;
        }
        System.out.println("The way is blocked.");
        return false;
	}
}