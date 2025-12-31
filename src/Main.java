import Controllers.Game.TicTacToeGame;
import Strategies.ConcreteStrategies.HumanStrategy;
import Strategies.PlayerStrategy;

public class Main {
    public static void main(String[] args) {
        PlayerStrategy playerXStrategy = new HumanStrategy("Player X");
        PlayerStrategy playerOStrategy = new HumanStrategy("Player O");
        TicTacToeGame game = new TicTacToeGame(playerXStrategy, playerOStrategy, 3,3);
        game.play();
    }
}