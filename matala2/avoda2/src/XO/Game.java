package XO;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class Game {
    protected String[][] gameBoard = new String[5][5];
    protected Players currentTurn = Players.X;
    protected boolean gameOver = false;

    public Game() {
        createBoard();
    }

    public synchronized boolean isGameOver() {
        return gameOver;
    }

    public synchronized void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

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

    public synchronized boolean isWinner(String symbol) {
        int count = 0;
        // row check
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                if (gameBoard[i][j].equals(symbol)) {
                    count++;
                    if (count == 4)
                        return true;
                } else{
                    count = 0;
                }
            }
            count = 0;
        }
        // col check
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                if (gameBoard[j][i].equals(symbol)) {
                    count++;
                    if (count == 4)
                        return true;
                } else{
                    count = 0;
                }
            }
            count = 0;
        }
        // diagonal
        // אלכסון יורד ימינה
        for(int i=0; i<=gameBoard.length-4; i++){
            for(int j=0; j<=gameBoard.length-4; j++){
                if (gameBoard[i][j].equals(symbol)
                        && gameBoard[i + 1][j + 1].equals(symbol)
                        && gameBoard[i + 2][j + 2].equals(symbol)
                        && gameBoard[i + 3][j + 3].equals(symbol)){return true;}
            }
        }
        // אלכסון יורד שמאלה
        for (int i = 0; i <= gameBoard.length - 4; i++) {
            for (int j = 3; j < gameBoard.length; j++) {
                if (gameBoard[i][j].equals(symbol)
                        && gameBoard[i + 1][j - 1].equals(symbol)
                        && gameBoard[i + 2][j - 2].equals(symbol)
                        && gameBoard[i + 3][j - 3].equals(symbol)) {
                    return true;
                }
            }
        }
        return false;
    }

    public enum Players{
        X,
        O
    }

    public synchronized Players getTurn() {
        return currentTurn;
    }

    public synchronized void switchTurn(){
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
