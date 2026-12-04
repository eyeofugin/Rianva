package game.skills.heroes.marximus;

import game.effects.Effect;
import game.effects.status.Advantage;
import game.effects.status.Bleeding;
import game.effects.status.Poisoned;
import game.entities.Hero;
import game.skills.Skill;

import java.util.List;

public class S_Commandante extends Skill {

    @Override
    public void customTargetEffect(Hero target) {
        if (hero.hasPermanentEffect(Advantage.class)) {
            hero.getEffects().stream()
                    .filter(e -> e.subTypes.contains(Effect.SubType.BUFF))
                    .forEach(e -> {
                        target.addEffect(e.copy(), hero);
                    });
        }
    }
}
