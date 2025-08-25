package tic_tac_toe;

//this class basically depicts a player
public class Player {
    public String name;
    public PlayingPiece piece;

    Player(String name, PlayingPiece p){
        this.name = name;
        this.piece = p;
    }

}
