package game;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * All the tests, in a bottom-up integration order:
 * the classes that use nothing else first, the whole game last.
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({
    items.ItemIT.class, items.BagIT.class, items.FoodIT.class, items.WeaponIT.class, items.KeyIT.class,
    world.LocationIT.class, world.SimpleExitIT.class, world.LockedExitIT.class, world.CodeExitIT.class,
    characters.MonsterIT.class, characters.NpcIT.class, characters.HeroIT.class,
    spells.CommandSpellIT.class, spells.HealSpellIT.class,
    commands.GoCommandIT.class, commands.TakeCommandIT.class, commands.UseCommandIT.class,
    commands.AttackCommandIT.class, commands.TalkCommandIT.class, commands.QuitCommandIT.class,
    commands.HelpCommandIT.class, commands.LookCommandIT.class,
    game.GameIT.class
})
public class GameTestSuite {

}
