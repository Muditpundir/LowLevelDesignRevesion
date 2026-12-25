package LLd.TicTacToeV2.entities;

import lombok.Data;

@Data
public class Player {
    public String name;
    public  char symbol;
    public  Player(String name,char ch){
        this.name=name;
        this.symbol=ch;
    }
}
