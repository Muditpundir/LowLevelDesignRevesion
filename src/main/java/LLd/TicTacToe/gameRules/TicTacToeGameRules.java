package LLd.TicTacToe.gameRules;

import LLd.TicTacToe.Entity.BoardEntity;
import LLd.TicTacToe.Entity.Move;
import LLd.TicTacToe.Entity.User;

public class TicTacToeGameRules implements GameRule{
    public BoardEntity boardEntity;
    public TicTacToeGameRules(int r,int c){
        boardEntity=new BoardEntity(r,c);
    }
    @Override
    public boolean checkWin() {
        boolean res=false;
        res=checkDiagonalWin();
        res=res||checkHorizontalWin();
        res=res||checkVerticalWin();
        return res;
    }

    @Override
    public boolean checkDraw() {
          int cnt= boardEntity.getEmptyCells();
          if(checkWin()==false&&cnt==0)return true;
          return false;
    }

    @Override
    public boolean checkValidMove(Move move) {

        int x=move.getRow(),y=move.getColumn();//user
        int n=boardEntity.getNumberOfRows(),m=boardEntity.getNumberOfColumns();//board;
        if(x<0||y<0||x>=n||y>=m)return  false;
          return boardEntity.getCharAt(move.getRow(),move.getColumn())=='#';
    }

    @Override
    public int getTotalMoves() {
        int n=boardEntity.getNumberOfRows();
        int m=boardEntity.getNumberOfColumns();
        return n*m;
    }



    public  boolean checkHorizontalWin(){
        int n=boardEntity.getNumberOfRows();
        int m=boardEntity.getNumberOfColumns();
        for(int i=0;i<n;i++){
            boolean pos=boardEntity.getCharAt(i,0)!='#';
            for(int j=1;j<m;j++){
                if(boardEntity.getCharAt(i,j)!=boardEntity.getCharAt(i,j-1)){
                    pos=false;break;
                }
            }
            if(pos)return  true;
        }
        return  false;
    }

    public  boolean checkVerticalWin(){
        int n=boardEntity.getNumberOfRows();
        int m=boardEntity.getNumberOfColumns();
        for(int i=0;i<m;i++){
            boolean pos=boardEntity.getCharAt(0,i)!='#';
            for(int j=1;j<n;j++){
                if(boardEntity.getCharAt(j,i)!=boardEntity.getCharAt(j-1,i)){
                    pos=false;break;
                }
            }
            if(pos)return  true;
        }
        return  false;
    }
    public  boolean checkDiagonalWin(){
        int n=boardEntity.getNumberOfRows();
        int m=boardEntity.getNumberOfColumns();
        if(boardEntity.getCharAt(n/2,n/2)=='#')return false;
        boolean pos=true;
        for(int i=1;i<n;i++) {
            if (boardEntity.getCharAt(i, i) != boardEntity.getCharAt(i - 1, i - 1)) {
                pos = false;
                break;
            }
        }
        if(pos)return  true;
        for(int i=1;i<boardEntity.getNumberOfRows();i++){
            if (boardEntity.getCharAt(i-1, m-i) != boardEntity.getCharAt(i , m-i - 1)) {
                pos = false;
                break;
            }
        }
        return  pos;
    }

    public boolean markMove(User user,Move move){
        boardEntity.markCell(user,move);
        return  true;
    }
    public boolean printBoard(){
        boardEntity.printBoard();
        return true;
    }
}
