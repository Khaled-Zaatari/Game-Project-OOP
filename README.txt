ADVENTURE GAME - POO & IHM 1, L3 Informatique, Universite de Poitiers
Authors: El Zaatari Khaled, Ben Said Zaineb

A text-based adventure game played in the console, in the style of
Colossal Cave Adventure.

1. REQUIREMENTS
   - A JDK (Java Development Kit), version 8 or above (javac and java must work).
   - To run the tests only: JUnit 4 (junit4.jar and hamcrest-core.jar).
     On Ubuntu: sudo apt install junit4

2. COMPILE
   The sources are organised in packages (one folder per package) in src/.
   Go into the src folder and compile the main class; javac compiles
   automatically all the classes it uses:

       cd src
       javac game/Game.java

   (To compile every file of every package: javac */*.java)

3. PLAY
   From the src folder:

       java game.Game

   The game reads what you type in the console, word by word, in the form
   COMMAND [ARGS]. Type "help" to list the commands you can use.

   Commands:
     go <location> [code]   move to a neighbouring location (the optional code
                            opens an exit protected by a secret code)
     help                   list the commands the hero can currently use
     look [thing ...]       describe the current location, or the things you name
     take <item>            put an item from the location in your backpack
     use <item> [item]      use an item, alone or on another item
     attack <character>     attack a character
     talk <character>       talk to a character (some of them cast a spell)
     quit                   quit the game

   The list of commands changes during the game: some characters cast spells
   that give the hero a new command (for example, "use" is learned by talking
   to the chef).

   Goal: find the key, go through the locked door of the library, cross the
   dungeon and open the vault with the secret code to win. The game is lost
   if the hero dies, or if you quit.

4. TESTS
   The tests are written with JUnit 4, like in TP3: one test class per class
   (XxxIT), in the same package as the class, in the test/ folder, and a test
   suite (game/GameTestSuite) that runs all of them.

   To compile and run all the tests, from the folder that contains src/ and test/:

       export CLASSPATH=src:test:/usr/share/java/junit4.jar:/usr/share/java/hamcrest-core.jar
       javac test/*/*.java
       java org.junit.runner.JUnitCore game.GameTestSuite

   (With NetBeans, as in TP3: right click on GameTestSuite, then Test File.)

   Types of tests:
     - Unit tests: each class is tested alone (items/, world/, characters/,
       spells/): bag capacity, exits (simple, locked by a key, protected by a
       code), hero (moves, takes, commands, attack), monsters, npcs, spells.
     - White-box tests: chosen from the structure of the code, to cover every
       branch (for example LockedExitIT: empty backpack, item that is not a
       key, wrong key, right key; CommandSpellIT: target that is a hero or not).
     - Integration tests: the classes are then tested together, in a bottom-up
       order (the order of the classes in GameTestSuite): the commands
       (commands/) work on a real Game with its map, hero and items.
     - Functional (black-box) tests, written from the specification: the 7
       mandatory commands exist, the command list can change (a spell adds
       a command), a new command can be added, and whole scenarios of the
       player (win, lose, quit) in game/GameIT.
     - Non-regression: the whole suite can be run again after each change.

5. CONTENT OF THE ARCHIVE
   src/game        Game (main class, input loop), GameStatus
   src/commands    Command and its subclasses (GO, HELP, LOOK, TAKE, USE, ATTACK, TALK, QUIT)
   src/world       Location, Exit, SimpleExit, LockedExit, CodeExit
   src/items       Item, Food, Weapon, Key, Bag (the backpack)
   src/characters  GameCharacter, Hero, Monster, Npc
   src/spells      Bewitchable, Spellcaster, Spell, CommandSpell, HealSpell
   test/           JUnit tests (same packages as src/)
   docs/           UML class diagram
