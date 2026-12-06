package commands;

import characters.Hero;
import game.Game;
import items.Item;

import java.util.List;

public class TakeCommand extends Command {

	public TakeCommand() {
		super("take", "Take <item> from the current location.");
	}

	@Override 
	public boolean execute(Game g, List<String> args) {
		if (args.isEmpty()) {
			System.out.println("Take what?");
			return false;
		}
		Hero hero = g.getHero();
		Item item = hero.getLocation().findItem(args.get(0));
		if (item == null) {
			System.out.println("There is no " + args.get(0) + ".");
			return false;
		}
		if (hero.take(item)) {
			System.out.println("You take the " + item.getName() + ".");
			return true;
		}
		System.out.println("Your backpack is too full for the" + item.getName() + ".");
		return false;
	}
}