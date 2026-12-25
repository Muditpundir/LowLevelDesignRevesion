package LLd.TicTacToe.gameRules;

import LLd.TicTacToe.Entity.Move;
import LLd.TicTacToe.Entity.User;

public interface GameRule {
    public boolean checkWin();
    public boolean checkDraw();


    boolean checkValidMove(Move move);
    public int getTotalMoves();
    public boolean markMove(User user,Move mOve);


    public boolean printBoard();
}
