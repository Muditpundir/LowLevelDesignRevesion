package org.example;

import LLd.TicTacToe.Console.TicTacToeConsole;
import LLd.TicTacToe.Entity.User;
import LLd.TicTacToe.gameRules.GameRule;
import LLd.TicTacToe.gameRules.TicTacToeGameRules;
import LLd.TicTacToeV2.console.TicTacToeGameConsole;
import LLd.TicTacToeV2.context.Game;
import LLd.TicTacToeV2.entities.Board;
import LLd.TicTacToeV2.entities.Player;
import LLd.TicTacToeV2.strategy.DiagonalWinning;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Player> players=new ArrayList<>();
        players.add(new Player("Mudit",'X'));
        players.add(new Player("Mayank",'0'));
        Game game=new Game(new DiagonalWinning(),new Board(3),players,new TicTacToeGameConsole());
        game.play();

    }
}