import java.util.ArrayList;

public class Game {
	private Hero hero;
	private Location start;
	private Map<String, Location> locations;
	private Map<String, Command> commands;
	private Scanner scanner;
	private GameStatus status;
	private Location finalLocation;
	public Hero unnamed_Hero_;
	public ArrayList<Command> unnamed_Command_ = new ArrayList<Command>();
	public ArrayList<Location> unnamed_Location_ = new ArrayList<Location>();
	public GameStatus unnamed_GameStatus_;

	public Game() {
		throw new UnsupportedOperationException();
	}

	public void play() {
		throw new UnsupportedOperationException();
	}

	public void end(GameStatus s) {
		throw new UnsupportedOperationException();
	}

	public void addLocation(Location l) {
		throw new UnsupportedOperationException();
	}

	public Location getLocation(String name) {
		throw new UnsupportedOperationException();
	}

	public Location getStart() {
		return this.start;
	}

	public Hero getHero() {
		return this.hero;
	}

	public GameStatus getStatus() {
		return this.status;
	}

	public void registerCommand(Command c) {
		throw new UnsupportedOperationException();
	}

	public Map<String, Command> getCommands() {
		return this.commands;
	}

	public static void main(String[] args) {
		throw new UnsupportedOperationException();
	}

	public void setFinalLocation(Location l) {
		this.finalLocation = l;
	}

	public void checkEnd() {
		throw new UnsupportedOperationException();
	}
}