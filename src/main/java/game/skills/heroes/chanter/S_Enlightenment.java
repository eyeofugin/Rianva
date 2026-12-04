
package game.skills.heroes.chanter;

import game.effects.globals.RedDwarf;
import game.entities.Hero;
import game.skills.Skill;
import game.skills.logic.Stat;

public class S_Enlightenment extends Skill {
    @Override
    public void oncePerActivationEffect() {
        Hero left = hero.arena.getAtPosition(hero.getPosition() - 1);
        Hero right = hero.arena.getAtPosition(hero.getPosition() + 1);
        addEffect(left);
        addEffect(right);
    }

    private void addEffect(Hero ally) {
        if (ally != null && ally.team.equals(hero.team)) {
            ally.addResource(Stat.CURRENT_ENERGY, Stat.ENERGY, 1, hero, this, null, null, false);
            ally.coolDown(1);
            if (hero.arena.hasGlobalEffect(RedDwarf.class)) {
                hero.arena.extraTurn(ally);
            }
        }
    }
}
