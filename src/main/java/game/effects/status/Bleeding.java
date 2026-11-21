package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;
import game.skills.logic.DamageMode;

public class Bleeding extends Effect {

    public void endOfTurn(ConnectionPayload pl) {
        this.hero.percentageDamage((double)keyValues.get("Percentage"), this.damageType, DamageMode.EFFECT, this.origin, null, this, null, 0);
    }
}
