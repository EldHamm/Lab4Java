package lr4;

import java.util.Random;

public class Task5 {

    public static void main(String[] args) {
        Random random = new Random();

        int rows = 3;
        int columns = 5;

        int[][] array = new int[rows][columns];

        System.out.println("Исходный массив:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[i][j] = random.nextInt(10);
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        int[][] newArray = new int[columns][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                newArray[j][i] = array[i][j];
            }
        }

        System.out.println("Массив после замены строк и столбцов:");

        for (int i = 0; i < columns; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(newArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}