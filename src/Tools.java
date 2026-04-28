public class Tools {
    //Добавление хода в поле
    public static String[][] enteringMove(String[][] arrayMove, int x, int y, String queue){
        arrayMove[x-1][y-1] = queue;
        return arrayMove;
    }

    //Проверка корректности ввода координат
    public static boolean coorError(int x, int y, String[][] arr, String nullStr){
        if (x > arr.length || y > arr.length || x <= 0 || y <= 0 || !nullStr.equals(arr[x-1][y-1])){
            return false;
        }else{
            return true;
        }
    }

    //раздел
    public static void razdel(String s){
        for (int i = 0; i < 50; i++) {
            System.out.print(s);
        }
        System.out.println();
    }

    //Печать строчного массива
    public static void printArray(String[][] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }

    //Печать числового массива
    public static void printArray(int[][] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }
}
