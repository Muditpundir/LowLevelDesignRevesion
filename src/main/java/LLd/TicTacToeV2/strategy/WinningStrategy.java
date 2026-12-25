package LLd.TicTacToeV2.strategy;

import LLd.TicTacToeV2.entities.Board;
import LLd.TicTacToeV2.entities.Player;

public interface WinningStrategy {
    public  boolean isWin(Board board, Player player);
}
