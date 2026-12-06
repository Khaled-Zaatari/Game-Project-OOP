package spells;

import characters.Hero;

public class CommandSpell extends Spell {
	private String commandName;
	private boolean addsCommand;

	public CommandSpell(String name, String commandName, boolean addsCommand) {
		super(name);
		this.commandName = commandName;
		this.addsCommand = addsCommand;
	}

	@Override
	public void applyTo(Bewitchable target) {
		if(target instanceof Hero){
			Hero h = (Hero) target;
			if(this.addsCommand){
				h.addCommand(this.commandName);
				System.out.println("You can now use the command: " + this.commandName);
			}
			else{
				h.removeCommand(this.commandName);
				System.out.println("You can no longer use the command: " + this.commandName);
			}
		}
	}
}