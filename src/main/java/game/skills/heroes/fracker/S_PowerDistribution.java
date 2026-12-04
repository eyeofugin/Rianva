package game.skills.heroes.fracker;

import game.effects.hero.Consumption;
import game.skills.Skill;

public class S_PowerDistribution extends Skill {
    @Override
    public void oncePerActivationEffect() {
        int stacks = hero.getPermanentEffectStacks(Consumption.class);
        hero.heal(5 * stacks, hero, this, null, null, false);
        if (stacks > 5) {
            hero.removeNegativeEffects();
        }
    }
}
