ADVENTURE GAME - POO, L3 Informatique, Universite de Poitiers
Authors: El Zaatari Khaled, Ben Said Zaineb

A text-based adventure game played in the console, in the style of
Colossal Cave Adventure.

1. REQUIREMENTS
   - A JDK (Java Development Kit), version 8 or above (javac and java must work).

2. INSTALL (compile)
   Open a terminal in the folder that contains src/ and test/ (the folder
   where you unzipped the archive), then run:

       mkdir -p bin
       javac -d bin $(find src -name "*.java")

3. USE (run the game)

       java -cp bin game.Game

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
//(working on it)

5. CONTENT OF THE ARCHIVE
   src/game        Game (main class, input loop), GameStatus
   src/commands    Command and its subclasses (GO, HELP, LOOK, TAKE, USE, ATTACK, TALK, QUIT)
   src/world       Location, Exit, SimpleExit, LockedExit, CodeExit
   src/items       Item, Food, Weapon, Key, Bag (the backpack)
   src/characters  GameCharacter, Hero, Monster, Npc
   src/spells      Bewitchable, Spellcaster, Spell, CommandSpell, HealSpell
   test/           unit tests and scenario tests
   docs/           UML class diagram (Adventure Game.jpg)
