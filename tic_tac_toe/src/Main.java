import tic_tac_toe.Game;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the tic tac toe game....");
        Game game = new Game();
        String winner = game.startGame();
        System.out.println("Winner: " + winner);
        }
    }