package game.effects.status;

import framework.connector.ConnectionPayload;
import game.effects.Effect;

public class Relaxed extends Effect {

    public void endOfTurn(ConnectionPayload pl) {
        this.hero.percentageEnergy((int)keyValues.get("Percentage"), this.origin, null, this, null, false);
    }
}
