package commands;

import game.Game;

import java.util.List;

public abstract class Command{
	protected String name;
	protected String description;

	public Command(String name, String description) {
		this.name = name;
		this.description = description;
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public abstract boolean execute(Game g, List<String> args);
}