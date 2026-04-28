import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Game {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String PLAYER1 = "x";
    private static final String PLAYER2 = "o";
    private static final String NULL = "-";
    private static final int PLAYER1POINT = 1;
    private static final int PLAYER2POINT = -1;

    //Логика игры
    public static void gameLogic(){
        String[][] gamePole = new String[3][3];
        for (int i = 0; i < gamePole.length; i++) {
            Arrays.fill(gamePole[i], NULL);
        }

        boolean queuePlayer = true;

        while (true){
            Tools.razdel("-");
            Tools.printArray(gamePole);
            gamePole = queue(queuePlayer, gamePole);
            queuePlayer = !queuePlayer;

            if (checkWin(gamePole)){
                System.out.println("Победа\n" +
                        (!queuePlayer ? "Выиграл игрок 1 (КРЕСТИК)" : "Выиграл игрок 2 (НОЛИК)"));
                break;
            }

            if (checkDrawGame(gamePole)){
                System.out.println("Ничья!");
                break;
            }

        }
    }

    //Логика игры с ботом
    public static void gameLogicForBot(){
        String[][] gamePole = new String[3][3];
        for (int i = 0; i < gamePole.length; i++) {
            Arrays.fill(gamePole[i], NULL);
        }

        boolean queuePlayer = true;
        boolean queueBot = true;
        System.out.println("Выберите фигуру:\n 1 - x, 2 - o");
        while (true){
            int xyq = scanner.nextInt();
            if (xyq == 1){
                queueBot = false;
                System.out.println("Успешно! Вы - x");
                break;
            } else if (xyq == 2) {
                System.out.println("Успешно! Вы - o");
                break;
            } else{
                System.out.println("Некорректный ввод");
            }
        }

        while (true){
            Tools.razdel("-");
            Tools.printArray(gamePole);
            if (queueBot == queuePlayer){
                gamePole = queueBot(queuePlayer, gamePole);
            }else{
                gamePole = queue(queuePlayer, gamePole);
            }
            queuePlayer = !queuePlayer;

            if (checkWin(gamePole)){
                System.out.println("Победа\n" +
                        (!queuePlayer ? "Выиграл игрок 1 (КРЕСТИК)" : "Выиграл игрок 2 (НОЛИК)"));
                if (queueBot == !queuePlayer) System.out.println("Победа бота");
                break;
            }

            if (checkDrawGame(gamePole)){
                System.out.println("Ничья!");
                break;
            }

        }
    }

    private static String[][] queue(boolean qPlayer, String[][] gPole){
        Tools.razdel("-");
        System.out.println(qPlayer ? "Ход крестик: " : "Ход нолик: ");
        String player = qPlayer ? PLAYER1 : PLAYER2;
        int x, y;
        while (true){
            x = scanner.nextInt();
            y = scanner.nextInt();
            if (Tools.coorError(x, y, gPole, NULL)){
                return Tools.enteringMove(gPole, x, y, player);
            }else{
                System.out.println("Невернный ввод!!!");
            }
        }
    }

    private static String[][] queueBot(boolean qPlayer, String[][] gPole){
        Tools.razdel("-");
        System.out.println(qPlayer ? "Ход бота - крестик: " : "Ход бота - нолик: ");
        Random random = new Random();
        String player = qPlayer ? PLAYER1 : PLAYER2;
        int x, y;

        while (true){
            x = random.nextInt(3) + 1;
            y = random.nextInt(3) + 1;
            if (Tools.coorError(x, y, gPole, NULL)){
                return Tools.enteringMove(gPole, x, y, player);
            }
        }
    }

    //Проверка ничьи
    private static boolean checkDrawGame(String[][] arrPole){
        int countNull = 0;

        for (int i = 0; i < arrPole.length; i++) {
            for (int j = 0; j < arrPole[i].length; j++) {
                if (arrPole[i][j].equals(NULL)){
                    countNull++;
                }
            }
        }

        return countNull == 0;
    }

    //Алгоритм проверки победы
    private static boolean checkWin(String[][] arrPole){
        boolean result = false;
        int[][] countGame = new int[3][3]; //счетчик
        for (int i = 0; i < countGame.length; i++) {
            Arrays.fill(countGame[i], 0);
        }

        for (int i = 0; i < arrPole.length; i++) {
            for (int j = 0; j < arrPole[i].length; j++) {
                int point = 0;
                if (arrPole[i][j].equals(PLAYER1)){
                    point = PLAYER1POINT;
                }else if (arrPole[i][j].equals(PLAYER2)){
                    point = PLAYER2POINT;
                }
                if (i == 0) countGame[0][0] += point; //строка 1
                if (i == 1) countGame[0][1] += point; //строка 2
                if (i == 2) countGame[0][2] += point; //строка 3
                if (j == 0) countGame[1][0] += point; //столбец 1
                if (j == 1) countGame[1][1] += point; //столбец 2
                if (j == 2) countGame[1][2] += point; //столбец 3
                if (i == j) countGame[2][0] += point; //главная диагональ, ниже альтернативная
                if ((i == 1 && j == 1) || (i == 0 && j == 2) || (i == 2 && j == 0)) countGame[2][1] += point;
            }
        }

        for (int i = 0; i < countGame.length; i++) {
            for (int j = 0; j < countGame[i].length; j++) {
                if (countGame[i][j] == 3 || countGame[i][j] == -3){
                    result = true;
                    break;
                }
            }
        }
        return result;
    }
}
