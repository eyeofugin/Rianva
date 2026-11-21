package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;

public class Recovering extends Effect {

    public void endOfTurn(ConnectionPayload pl) {
        this.hero.percentageHeal((int)keyValues.get("Percentage"), this.origin, null, this, null, false);
    }
}
