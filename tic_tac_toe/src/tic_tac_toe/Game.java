package tic_tac_toe;

//this will handle the flow of the game

import java.util.ArrayDeque;
import java.util.Scanner;

public class Game {
    ArrayDeque<Player> players; //queue of players playing the game
    Board board;

    void initialize(){
        //initialized the players
        players = new ArrayDeque<>();
        Player p1 = new Player("one",new PlayingPieceO());
        players.addFirst(p1);
        Player p2 = new Player("two",new PlayingPieceX());
        players.addLast(p2);

        //initialized the board
        board = new Board(3);
    }

    public Game(){
        initialize(); //initialize the players and the board
    }

    public String startGame(){
        String result;
        while(true){
            //before a player making a turn, check if the board is filled or not
            if(board.isFull()){
                result = "Tie";
                break;
            }

            //take the player out whose turn it is to play
            Player p = players.removeFirst();

            Scanner sc = new Scanner(System.in);
            //ask the player to choose position where he/she wants to play
            System.out.println("Player: " + p.name + " . Choose row : ");
            int row = sc.nextInt();
            System.out.println("Player: " + p.name + " . Choose column : ");
            int column = sc.nextInt();

            //now make the move
            boolean isMovePlayed = board.makeMove(row, column, p.piece);
            if(!isMovePlayed){
                System.out.println("Invalid move. Please try again!");
                players.addFirst(p);
                continue;
            }
            players.addLast(p);
            //check if there is a winner
            System.out.println("Move played successfully!");
            boolean isWinner = board.checkWinner(p.piece, row, column);
            if(isWinner){
                result = p.name;
                break;
            }
        }

        return result;
    }
}
