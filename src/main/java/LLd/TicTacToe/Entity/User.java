package LLd.TicTacToe.Entity;

import lombok.Data;

@Data
public class User {
    public String name;
    public char symbol;

    public  User(String name,char symbol){
        this.name=name;
        this.symbol=symbol;
    }
}
