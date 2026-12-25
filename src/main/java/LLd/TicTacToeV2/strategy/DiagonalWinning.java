package LLd.TicTacToeV2.strategy;

import LLd.TicTacToeV2.entities.Board;
import LLd.TicTacToeV2.entities.Player;

public class DiagonalWinning implements WinningStrategy{
    @Override
    public boolean isWin(Board board, Player player) {
        boolean win=false;
        return horizontal(board,player)||vertical(board,player)||diagnoal(board,player);
    }

    public  boolean horizontal(Board board,Player player){
        int n=board.getN();
        for(int i=0;i<n;i++){
            boolean pos=true;
            for(int j=0;j<n;j++) {
                if (board.getSymbol(i, j) != player.getSymbol()) pos = false;
            }
            if(pos)return pos;
        }
        return false;


    }
    public  boolean vertical(Board board,Player player){

        int n=board.getN();
        for(int i=0;i<n;i++){
            boolean pos=true;
            for(int j=0;j<n;j++) {
                if (board.getSymbol(j, i) != player.getSymbol()) pos = false;
            }
            if(pos)return pos;
        }
        return false;
    }
    public   boolean diagnoal(Board board,Player player){
        int n=board.getN();
        boolean pos=true;
        for(int i=0;i<n;i++){
            if(board.getSymbol(i,i)!=player.getSymbol())pos=false;
        }
        if(pos)return pos;
        pos=true;
        for(int i=0;i<n;i++){
            if(board.getSymbol(i,n-i-1)!=player.getSymbol())pos=false;
        }
        return pos;
    }


}
