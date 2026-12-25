package LLd.TicTacToe.Entity;

public class BoardEntity {

    private char grid[][];

    public BoardEntity(int n,int  m){
        grid=new char[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++)grid[i][j]='#';
        }
    }
    public boolean markCell(User user,Move move){
        grid[move.getRow()][move.getColumn()]=user.getSymbol();
        return  true;
    }
    public  int getNumberOfRows(){return grid.length;}
    public  int getNumberOfColumns(){return  grid[0].length;}

    public  char getCharAt(int i,int j){
        return  grid[i][j];
    }
    public  void printBoard(){
        int n=this.getNumberOfRows();
        int m=this.getNumberOfColumns();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }
    }
    public  int getEmptyCells(){
        int n=grid.length;
        int m=grid[0].length;
        int cnt=0;
        for(int i=0;i<n;i++){

            for(int j=0;j<m;j++) {
                if(grid[i][j]=='#')cnt++;
            }
        }
        return  cnt;
    }

}
