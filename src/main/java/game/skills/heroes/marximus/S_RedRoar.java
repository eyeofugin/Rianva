package game.skills.heroes.marximus;

import game.effects.status.Advantage;
import game.effects.status.Flawless;
import game.entities.Hero;
import game.libraries.EffectLibrary;
import game.skills.Skill;

public class S_RedRoar extends Skill {

    @Override
    public void customTargetEffect(Hero target) {
        boolean hasAdv = hero.hasPermanentEffect(Advantage.class.getName());
        hero.getAllies().forEach(a -> {
            a.addEffect(EffectLibrary.getEffect(Flawless.class.getName(), 0, 1, null), hero);
            if (hasAdv) {
                a.addEffect(EffectLibrary.getEffect(Advantage.class.getName(), 0, 0, null), hero);
            }
        });
    }
}
