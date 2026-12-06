package commands;

import characters.Hero;
import game.Game;
import items.Item;

import java.util.List;

public class UseCommand extends Command {

	public UseCommand() {
		super("use", "Use an item from your inventory.");
	}

	@Override 
	public boolean execute(Game g, List<String> args) {
		if (args.isEmpty()) {
			System.out.println("Use what?");
			return false;
		}
		Hero hero = g.getHero();
		Item item = hero.getBackpack().find(args.get(0));
		if (item == null) {
			System.out.println("You don't have a " + args.get(0) + ".");
			return false;
		}
		Item target = null;
		if (args.size() > 1) {
			target = hero.getBackpack().find(args.get(1));
			if (target == null) {
				target = hero.getLocation().findItem(args.get(1));
			}
			if (target == null) {
				System.out.println("There is no " + args.get(1) + " here.");
				return false;
			}
		}
			return item.use(hero, target);
	}
}