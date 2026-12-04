package game.skills.heroes.fracker;

import game.effects.hero.Consumption;
import game.entities.Hero;
import game.skills.Skill;
import game.skills.logic.Stat;

public class S_StarSucker extends Skill {

    @Override
    public void customTargetEffect(Hero target) {
        int stacks = hero.getPermanentEffectStacks(Consumption.class);
        target.addResource(Stat.CURRENT_ENERGY, Stat.ENERGY, -1 * stacks / 2, hero, this, null, null, false);
    }
}
