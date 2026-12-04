package game.skills.heroes.fracker;

import game.effects.hero.Consumption;
import game.entities.Hero;
import game.skills.Skill;

public class S_HeatExpulsion extends Skill {
    @Override
    public int getDmgWithMulti(Hero target) {
        int stacks = hero.getPermanentEffectStacks(Consumption.class);
        dmg = stacks * 10;
        return getDmg(target) + getDmgMultiBonus();
    }
    @Override
    public void customTargetEffect(Hero target) {
        hero.removeEffectByName(Consumption.class.getName());
    }
}
