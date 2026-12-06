package commands;

import characters.GameCharacter;
import characters.Hero;
import game.Game;

import java.util.List;

public class AttackCommand extends Command {

	public AttackCommand() {
		super("attack", "Attack a character.");
	}

	@Override 
	public boolean execute(Game g, List<String> args) {
		if (args.isEmpty()) {
			System.out.println("Attack whom?");
			return false;
		}
		Hero hero = g.getHero();
		GameCharacter target = hero.getLocation().findCharacter(args.get(0));
		if (target == null) {
			System.out.println("There is no " + args.get(0) + " here.");
			return false;
		}
		hero.attack(target);
		System.out.println("You attack " + target.getName() + ". It has " + target.getHealthPoints() + " HP left.");
		if (!target.isAlive()){
			hero.getLocation().removeCharacter(target);
			System.out.println(target.getName() + " has been defeated.");
		}
		else{
			target.attack(hero);
			System.out.println("You have " + hero.getHealthPoints() + " HP left.");
		}
		return true;
	}
}