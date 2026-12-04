
package game.skills.heroes.wielder;

import game.skills.Skill;

public class S_Sow extends Skill {

    @Override
    public void oncePerActivationEffect() {
        hero.getAllies()
                .forEach(a -> {
                    int deltaPos = a.getPosition() - hero.getPosition();
                    if ((hero.isTeam2() && deltaPos > 0) || (!hero.isTeam2() && deltaPos < 0)) {
                        a.coolDown(1);
                    }
                });
    }
}
