import java.util.*;

public class TicTacToe {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Tools.razdel("=");
        System.out.println("Tic-tac-toe");
        while (true){
            Tools.razdel("=");
            System.out.println("Игра с ботом или вдвоём?\n1 - игрок, 2 - бот, другой символ - окончить игру");
            int gameMod = scanner.nextInt();
            if (gameMod == 1){
                Game.gameLogic();
            }else if (gameMod == 2){
                Game.gameLogicForBot();
            }else{
                break;
            }
        }
    }
}
