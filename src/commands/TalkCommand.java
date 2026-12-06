package commands;

import characters.GameCharacter;
import characters.Hero;
import characters.Npc;
import game.Game;

import java.util.List;

public class TalkCommand extends Command {

	public TalkCommand() {
		super("talk", "Talk <character> : talk to a character.");
	}

	public boolean execute(Game g, List<String> args) {
		if (args.isEmpty()) {
			System.out.println("Talk to whom?");
			return false;
		}
		Hero hero = g.getHero();
		GameCharacter target = hero.getLocation().findCharacter(args.get(0));
		if(!(target instanceof Npc)) {
			System.out.println("You can't talk to " + args.get(0) + ".");
			return false;
		}
		Npc npc = (Npc) target;
		System.out.println(npc.getName() + " says: \"" + npc.talk() + "\"");
		if(npc.getSpell() != null) {
			npc.cast(npc.getSpell(), hero);
			System.out.println(npc.getName() + " casts " + npc.getSpell().getName() + " on you!");
		}
		return true;
	}
}