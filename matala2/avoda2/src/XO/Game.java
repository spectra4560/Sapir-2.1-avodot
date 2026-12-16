package XO;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class Game {
    protected String[][] gameBoard = new String[5][5];
    protected Players currentTurn = Players.X;


    public void createBoard(){
        for (int i = 0; i < gameBoard.length; i++) {
            Arrays.fill(gameBoard[i], " ");
        }
    }

    public synchronized void printBoard(){
        for (int i=0; i<gameBoard.length; i++){
            for (int j=0; j<gameBoard[i].length; j++){
                System.out.print("| " + gameBoard[i][j] + "|");
            }
            System.out.println();
        }
    }

    public enum Players{
        X,
        O
    }

    public synchronized Players getTurn() {
        return currentTurn;
    }

    public synchronized void switchTorn(){
        currentTurn = (currentTurn == Players.X) ? Players.O : Players.X;
    }


    public synchronized ArrayList<Cell> getFreeCells(){
        ArrayList<Cell> freeCells = new ArrayList<>();

        for (int i=0; i<gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                if (gameBoard[i][j].equals(" ")) {
                    freeCells.add(new Cell(i, j));
                }
            }
        }
        return freeCells;
    }

    public synchronized void setPlayerChoice(int x, int y, String value){
        gameBoard[x][y] = value;
    }











}
