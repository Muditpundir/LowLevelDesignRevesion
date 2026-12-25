package LLd.TicTacToeV2.context;

import LLd.TicTacToe.gameRules.GameRule;
import LLd.TicTacToeV2.console.TicTacToeGameConsole;
import LLd.TicTacToeV2.entities.Board;
import LLd.TicTacToeV2.entities.Move;
import LLd.TicTacToeV2.entities.Player;
import LLd.TicTacToeV2.strategy.WinningStrategy;

import java.util.List;

public class Game {
    private WinningStrategy winningStrategy;
    private List<Player> playerList;
    private Board board;
    private TicTacToeGameConsole console;
    public Game(WinningStrategy winingStrategy,Board board,List<Player>playerList,TicTacToeGameConsole console){
       this.winningStrategy=winingStrategy;
       this.board=board;
       this.playerList=playerList;
       this.console=console;
    }

    private boolean isWin(Player p){
        return winningStrategy.isWin(board,p);

    }
    private boolean isDraw(Player player){
        int totalEmpty=board.getEmptyCells();
        return (winningStrategy.isWin(board,player)==false&&totalEmpty==0);
    }

    public  void play(){
        int totalPlayers=playerList.size();
        board.printTable();
        for(int i=0;i<board.totalMoves();i++){
            Player curentPlayer=playerList.get(i%totalPlayers);
            Move move=console.readInput();
            while(board.validMove(move)==false){
                  console.wrongMove();
                  move=console.readInput();
            }
            board.markMove(curentPlayer,move);
            if(isWin(curentPlayer)){
                console.printWin(curentPlayer);
                board.printTable();
                return ;
            }
            if(isDraw(curentPlayer)){
                console.printDraw(curentPlayer);
                board.printTable();
                return;
            }
            board.printTable();

        }

    }


}
