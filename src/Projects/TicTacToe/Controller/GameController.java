package Projects.TicTacToe.Controller;

import Projects.TicTacToe.Enum.GameStatus;
import Projects.TicTacToe.Model.Game;
import Projects.TicTacToe.Model.Player;
import Projects.TicTacToe.Service.WinningStrategy.WinningStrategy;

import java.util.List;

public class GameController {

    public Game createGame(int dimention, WinningStrategy winningStretegy, List<Player> players){
        return null;
    }
    public void displayGame(Game game){
        game.getCurrentBoard().displayBoard();
    }
    public Game replayGame(Game game){
        return null;
    }
    public GameStatus getGameStatus(){
        return null;
    }
    public Player checkWinner(Game game){
        return null;
    }

}
