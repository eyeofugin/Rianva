package game.skills.heroes.chanter;

import game.effects.globals.RedDwarf;
import game.entities.Hero;
import game.skills.Skill;
import game.skills.logic.Stat;

public class S_MaterialistStance extends Skill {
    @Override
    public void customTargetEffect(Hero target) {
        if (hero.arena.hasGlobalEffect(RedDwarf.class)) {
            target.addResource(Stat.CURRENT_ENERGY, Stat.ENERGY, 1, hero, this, null, null, null);
        }
    }
}
