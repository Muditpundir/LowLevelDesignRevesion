package LLd.TicTacToeV2.entities;

import lombok.Data;
import lombok.Getter;


public class Board {
    @Getter
    private final int n;

    private final char board[][];

    public  Board(int n){
        this.n=n;
        board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='#';
            }
        }
    }
    public  boolean validMove(Move move){
        if(move.getX()<0||move.getY()<0||move.getX()>=n||move.getY()>=n)return  false;
        return board[move.getX()][move.getY()]=='#';
    }

    public  boolean markMove(Player player,Move move){
        if(validMove(move)==false)return false;
        board[move.getX()][move.getY()]=player.getSymbol();
        return true;
    }
    public int totalMoves(){
        return  n*n;
    }
    public  void printTable(){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public  int getEmptyCells(){
        int cnt=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='#')cnt++;
            }
        }
        return  cnt;
    }
    public char getSymbol(int i,int j){
        return  board[i][j];
    }
}
