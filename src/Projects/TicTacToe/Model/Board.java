package Projects.TicTacToe.Model;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.List;


public class Board {
    private int dimention;
    private List<List<Cell>> matrix;
    private List<Player> players;

    public Board(int dimention){
        this.dimention = dimention; // this step need to understand
        for(int i=0; i<dimention; i++){ // outer arraylist
            matrix.add(new ArrayList<>()); // added inner arraylist
            for(int j=0; j<dimention; j++){
                matrix.get(i).add(new Cell(i,j)); // adding cell to each position
            }
        }
    }

    public void displayBoard(){
        for(int i=0; i<dimention; i++){
            List<Cell> cells = matrix.get(i);
            for(Cell cell : cells){
                cell.display();
            }
            System.out.println();
        }

    }


    public int getDimention() {
        return dimention;
    }

    public void setDimention(int dimention) {
        this.dimention = dimention;
    }

    public List<List<Cell>> getMatrix() {
        return matrix;
    }

    public void setMatrix(List<List<Cell>> matrix) {
        this.matrix = matrix;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }
}
