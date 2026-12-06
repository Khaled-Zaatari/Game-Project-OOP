package game;

import characters.Hero;
import characters.Monster;
import characters.Npc;
import commands.AttackCommand;
import commands.Command;
import commands.GoCommand;
import commands.HelpCommand;
import commands.LookCommand;
import commands.QuitCommand;
import commands.TakeCommand;
import commands.TalkCommand;
import commands.UseCommand;
import items.Bag;
import items.Food;
import items.Key;
import items.Weapon;
import spells.CommandSpell;
import spells.HealSpell;
import world.CodeExit;
import world.Location;
import world.LockedExit;
import world.SimpleExit;

import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Game {
	private Hero hero;
	private Location start;
	private Map<String, Location> locations = new HashMap<String, Location>();
	private Map<String, Command> commands = new LinkedHashMap<String, Command>();
	private Scanner scanner = new Scanner(System.in);
	private GameStatus status = GameStatus.RUNNING;
	private Location finalLocation;

	public Game() {
		//---Commands---
		registerCommand(new GoCommand());
		registerCommand(new LookCommand());
		registerCommand(new HelpCommand());
		registerCommand(new QuitCommand());
		registerCommand(new TakeCommand());
		registerCommand(new UseCommand());
		registerCommand(new AttackCommand());
		registerCommand(new TalkCommand());

		//---Map---
		Location mainHall = new Location("Main Hall", "You are in the main hall of the castle. You feel tiny in comparison to these vast halls");
		Location kitchen = new Location("Kitchen", "You are in the kitchen. It smells delicious, you spot a chef sitting down on the kitchen counter.");
		Location library = new Location("Library", "You are in the library. It is quiet and peaceful, you spot a librarian who hasn't lifted his head once to greet you.");
		Location vault = new Location("Vault", "You are in the Vault. Your eyes light up seeing the treasures hidden inside.");
		Location dungeon = new Location("Dungeon", "You are in the dungeon, you see a vault in the back of the room but goblins are guarding the entrance");

		mainHall.addExit("kitchen", new SimpleExit(kitchen));
		mainHall.addExit("library", new LockedExit(library, 1));

		kitchen.addExit("hall", new SimpleExit(mainHall));

		library.addExit("hall", new SimpleExit(mainHall));
		library.addExit("dungeon", new SimpleExit(dungeon));

		dungeon.addExit("vault", new CodeExit(vault, "1234"));
		dungeon.addExit("library", new SimpleExit(library));

		//---Items for the map---

		//Food
		kitchen.addItem(new Food("apple", "A juicy red apple.", 1, 10));
		kitchen.addItem(new Food("bread", "A loaf of bread.", 2, 15));
		//Weapons
		kitchen.addItem(new Weapon("Knife", "A sharp kitchen knife.", 1, 5));
		//Misc
		kitchen.addItem(new Key("key", "A small golden key", 1, 1));


		//---Characters for the map---
		//Npcs
		kitchen.addCharacter(new Npc("Chef", 50, "I am the chef of this castle. I can give you some food if you are hungry.", new CommandSpell("learn-use", "use", true)));
		mainHall.addCharacter(new Npc("Guard", 100, "I am the guard of this castle. I will protect it at all costs. They say the vault code is 1234", null));
		library.addCharacter(new Npc("librarian", 30, "Knowledge restores the body.", new HealSpell("restore", 20)));
		dungeon.addCharacter(new Monster("goblin", 40, 20));

		//Monsters
		mainHall.addCharacter(new Monster("rat", 15, 3));

		addLocation(mainHall);
		addLocation(kitchen);
		addLocation(library);
		addLocation(vault);
		addLocation(dungeon);
		setFinalLocation(vault);

		//Hero
		hero = new Hero("Hero", 100, new Bag("backpack", "Your Backpack", 0, 100), start);
		for (String commandName : commands.keySet()){
			if(!commandName.equals(("use"))){
				hero.addCommand(commandName);
			}
		}
	}

	public void play() {
		System.out.println("Welcome to the Adventure Game! Type 'help' to see the list of commands.");
		System.out.println(hero.getLocation().describe());
		while (status == GameStatus.RUNNING) {
			System.out.print("> ");
			if (!scanner.hasNextLine()) {
				end(GameStatus.LOST);
				break;
			}
			String line = scanner.nextLine().trim().toLowerCase();
			if (line.isEmpty()) {
				continue;
			}

			List<String> words = new ArrayList<String>(Arrays.asList(line.split("\\s+")));
			String commandName = words.remove(0);

			Command command = commands.get(commandName);
			if (command == null) {
				System.out.println("Unknown command: " + commandName);
			} 
			else if(!hero.canDo(commandName)){
				System.out.println("You cannot do that.");
			}
			else {
				command.execute(this, words);
			}
			checkEnd();
		}

		if (status == GameStatus.WON) {
			System.out.println("Congratulations! You have won the game!");
		} else if (status == GameStatus.LOST) {
			System.out.println("Game over. Better luck next time!");
		}
	}

	public void end(GameStatus s) {
		this.status = s;
	}

	public void addLocation(Location l) {
		this.locations.put(l.getName(), l);
		if (this.start == null) {
			this.start = l;
		}
	}

	public Location getLocation(String name) {
		return this.locations.get(name);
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
		this.commands.put(c.getName(), c);
	}

	public Map<String, Command> getCommands() {
		return this.commands;
	}

	public static void main(String[] args) {
		new Game().play();
	}

	public void setFinalLocation(Location l) {
		this.finalLocation = l;
	}

	public void checkEnd() {
		if (this.status != GameStatus.RUNNING) {
			return;
		}
		if(!this.hero.isAlive()) {
			this.end(GameStatus.LOST);
		}
		else if(this.hero.getLocation() == this.finalLocation) {
			this.end(GameStatus.WON);
		}
	}
}