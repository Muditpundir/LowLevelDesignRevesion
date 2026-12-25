package LLd.TicTacToeV2.console;


import LLd.TicTacToe.gameRules.TicTacToeGameRules;
import LLd.TicTacToeV2.context.Game;
import LLd.TicTacToeV2.entities.Move;
import LLd.TicTacToeV2.entities.Player;

import java.util.List;
import java.util.Scanner;

public class TicTacToeGameConsole {
    private Scanner sc;
    public TicTacToeGameConsole() {
        sc = new Scanner(System.in);
    }
    public void printWin(Player player) {
        System.out.println("You won !! " + player.getName());
    }
    public void printDraw(Player player) {
        System.out.println("Draw !!");
    }
    public Move readInput() {
        int x = sc.nextInt();
        int y = sc.nextInt();
        return new Move(x, y);
    }
    public void wrongMove() {
        System.out.println("Wrong move");
    }
}
