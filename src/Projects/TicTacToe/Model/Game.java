package Projects.TicTacToe.Model;

import Projects.TicTacToe.Enum.GameStatus;
import Projects.TicTacToe.Enum.PlayerType;
import Projects.TicTacToe.Exception.InvalidPlayer;
import Projects.TicTacToe.Exception.InvalidPlayerCount;
import Projects.TicTacToe.Exception.invalidSymbol;
import Projects.TicTacToe.Service.WinningStrategy.WinningStrategy;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Game {
    private int dimention;
    private Board currentBoard;
    private List<Player> players;
    private GameStatus gameStatus;
    private Player currentPlayer;
    private List<Board> boardStates; // for undo logic doremon approach
    private WinningStrategy winningStrategy;

    private Game( int dimention,Board currentBoard, Player currentPlayer , WinningStrategy winningStrategy) {
        this.dimention = dimention;
        this.currentBoard = currentBoard;
        this.players = new ArrayList<>();
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.currentPlayer = currentPlayer;
        this.boardStates = new ArrayList<>();
        this.winningStrategy = winningStrategy;
    }

    public int getDimention() {
        return dimention;
    }

    public void setDimention(int dimention) {
        this.dimention = dimention;
    }

    public Board getCurrentBoard() {
        return currentBoard;
    }

    public void setCurrentBoard(Board currentBoard) {
        this.currentBoard = currentBoard;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public List<Board> getBoardStates() {
        return boardStates;
    }

    public void setBoardStates(List<Board> boardStates) {
        this.boardStates = boardStates;
    }

    public WinningStrategy getWinningStrategy() {
        return winningStrategy;
    }

    public void setWinningStrategy(WinningStrategy winningStrategy) {
        this.winningStrategy = winningStrategy;
    }

    public Builder builder(){
        return new Builder();
    }
    public static class Builder{
        private int dimention;
        private Board currentBoard;
        private List<Player> players;
        private GameStatus gameStatus;
        private Player currentPlayer;
        private List<Board> boardStates;
        private WinningStrategy winningStrategy;

        public void setWinningStrategy(WinningStrategy winningStrategy) {
            this.winningStrategy = winningStrategy;
        }

        public void setCurrentBoard(Board currentBoard) {
            this.currentBoard = currentBoard;
        }

        public Builder setGameStatus(GameStatus gameStatus) {
            this.gameStatus = gameStatus;
            return this;
        }

        public Builder setDimention(int dimention) {
            this.dimention = dimention;
            return this;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder setCurrentPlayer(Player currentPlayer) {
            this.currentPlayer = currentPlayer;
            return this;
        }


        public Builder setCurrentBoard(List<Board> boardStates) {
            this.boardStates = boardStates;
            return this;
        }

        public void validatePlayers(){
         // validate that number of players if bot is there then N-1 and if not N-2
         // if they are going not then throw invalidPlayerCountException
            if(players.size() < dimention -2 || players.size() >= dimention){
                throw new InvalidPlayer("Player count should be N-2 or N-1");
            }

        }
        public void validateBotCount(){
            // validate botCount should not go beyond 1 or less than 0
            // if yes then throw invalidBotCount Exception
            int botCount=0;
            if(currentPlayer.getPlayerType().equals(PlayerType.BOT)){
                botCount++;
            }
            if(botCount > players.size() || botCount < 0){
                throw new InvalidPlayerCount("Bot Count should not be more than 1");
            }
        }
        public void validateSymbol(){
            // validate all symbols should be unique
            HashSet<Character> symbol = new HashSet<>();
            for(Player player: players){
                symbol.add(player.getSymbol());
            }
            if(symbol.size()!=players.size()){
                throw new invalidSymbol("Symbol should be unique or Symbol count not matching error");
            }
        }
        public void validate(){
            validatePlayers();
            validateBotCount();
            validateSymbol();
        }

        public Game Build(){
            return new Game(dimention,new Board(dimention),currentPlayer,winningStrategy);
        }

    }
}
