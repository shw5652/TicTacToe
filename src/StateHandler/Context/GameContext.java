package StateHandler.Context;

import StateHandler.ConcreteStates.XTurnState;
import StateHandler.GameState;
import Utility.Player;

public class GameContext {
    private GameState currState;

    public GameContext(){
        currState=new XTurnState();
    }

    public void setState(GameState state){
        this.currState=state;
    }

    public void next(Player player, boolean hasWon){
        currState.next(this, player, hasWon);
    }

    public boolean isGameOver(){
        return currState.isGameOver();
    }

    public GameState getCurrState(){
        return currState;
    }
}
