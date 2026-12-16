package XO;

public abstract class Game {
    protected String[][] gameBoard = new String[5][5];

    public void printBoard(){
        for (int i=0; i<gameBoard.length; i++){
            for (int j=0; j<gameBoard[i].length; j++){
                System.out.print("| " + gameBoard[i][j] + "|");
            }
            System.out.println();
        }
    }

    public enum getTurn{
        X,
        O
    }


    public void getFreeCells(){
        for (int i=0; i<gameBoard.length; i++){
            for (int j=0; j<gameBoard[i].length; j++){
                if(gameBoard[i][j].equals("X") || gameBoard[i][j].equals("O")){
                    System.out.print("|||");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public void setPlayerChoice(int x, int y, String value){
        gameBoard[x][y] = value;
    }











}
