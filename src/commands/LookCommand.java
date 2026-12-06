package commands;

import characters.GameCharacter;
import characters.Hero;
import game.Game;
import items.Bag;
import items.Item;

import java.util.List;

public class LookCommand extends Command {

	public LookCommand() {
		super("look", "Look at your surroundings.");
	}

	@Override
	public boolean execute(Game g, List<String> args) {
        Hero hero = g.getHero();
        if (args.isEmpty()) {
            System.out.println(hero.getLocation().describe());
            return true;
        }
        Bag bag = hero.getBackpack();
        for (String a : args) {
            Item item = hero.getLocation().findItem(a);
            if (item == null) {
                item = bag.find(a);
            }
            GameCharacter c = hero.getLocation().findCharacter(a);
            if (a.equalsIgnoreCase(bag.getName())) {
                System.out.println("Your backpack holds " + bag.getContent()
                        + " (" + bag.usedVolume() + "/" + bag.getCapacity() + ").");
            } else if (item != null) {
                System.out.println(item.getName() + ": " + item.getDescription());
            } else if (c != null) {
                System.out.println(c.getName() + " (" + c.getHealthPoints() + " HP)");
            } else {
                System.out.println("You can't see any " + a + ".");
            }
        }
        return true;
    }
}