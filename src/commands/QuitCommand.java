package commands;

import game.Game;
import game.GameStatus;

import java.util.List;

public class QuitCommand extends Command {

	public QuitCommand() {
		super("quit", "Quit the game.");
	}

	@Override
	public boolean execute(Game g, List<String> args) {
		System.out.println("You quit the game.");
		System.out.println("Thanks for playing!");
		g.end(GameStatus.LOST);
		return true;
	}
}