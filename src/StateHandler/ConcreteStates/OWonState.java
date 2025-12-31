package StateHandler.ConcreteStates;

import StateHandler.Context.GameContext;
import StateHandler.GameState;
import Utility.Player;

public class OWonState implements GameState {

    @Override
    public void next(GameContext context, Player player, boolean hasWon){

    }

    @Override
    public boolean isGameOver(){
        return true;
    }
}
