package Projects.TicTacToe.Service.WinningStrategy;

import Projects.TicTacToe.Model.Board;
import Projects.TicTacToe.Model.Move;
import Projects.TicTacToe.Model.Player;

public interface WinningStrategy {
    Player checkWinner(Board board, Move lastMove);
}
