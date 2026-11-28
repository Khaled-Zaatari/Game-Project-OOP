public abstract class Command extends TakeCommand {
	protected String name;
	protected String description;
	public Game unnamed_Game_;

	public Command(String name, String description) {
		throw new UnsupportedOperationException();
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public abstract boolean execute(Game g, List<String> args);
}