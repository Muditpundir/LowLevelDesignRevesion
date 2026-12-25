package LLd.TicTacToe.Console;

import LLd.TicTacToe.Entity.Move;
import LLd.TicTacToe.Entity.User;
import LLd.TicTacToe.gameRules.GameRule;
import LLd.TicTacToe.gameRules.TicTacToeGameRules;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Data
public class TicTacToeConsole {

    private List<User> userList;
    private GameRule gameRule;
    private   Scanner scanner=new Scanner(System.in);

    public TicTacToeConsole(GameRule gameRule){
        userList=new ArrayList<>();
        this.gameRule=gameRule;

    }
    public  void addUser(User user){
        userList.add(user);
    }

    public  void startGame(){
        int totalMoves= gameRule.getTotalMoves();
        int totalPlayers=userList.size();

            for(int i=0;i<totalMoves;i++){
                User crrPlayer = userList.get(i % totalPlayers);
                Move move=getCurrentMoveFromUser(crrPlayer);
                gameRule.markMove(crrPlayer,move);
                boolean done=false;
                if(gameRule.checkWin()){System.out.println("You won!! "+crrPlayer.getName());done=true;}
                if(gameRule.checkDraw()){System.out.println("Witdraww");done=true;}
                 gameRule.printBoard();
                if(done) return;

            }


    }
    public  Move getCurrentMoveFromUser(User user){
        Move move=new Move();
        move.setRow(scanner.nextInt());
        move.setColumn(scanner.nextInt());
        boolean validMove=gameRule.checkValidMove(move);
        if(validMove)return  move;
        else {
            System.out.println("Wrong move try again ");
            return  getCurrentMoveFromUser(user);
        }

    }



}
