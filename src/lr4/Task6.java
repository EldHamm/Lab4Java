package lr4;

import java.util.Random;

public class Task6 {

    public static void main(String[] args) {
        Random random = new Random();

        int rows = 4;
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

        int deleteRow = random.nextInt(rows);
        int deleteColumn = random.nextInt(columns);

        System.out.println("Удаляемая строка: " + deleteRow);
        System.out.println("Удаляемый столбец: " + deleteColumn);

        int[][] newArray = new int[rows - 1][columns - 1];

        int newRow = 0;

        for (int i = 0; i < rows; i++) {
            if (i == deleteRow) {
                continue;
            }

            int newColumn = 0;

            for (int j = 0; j < columns; j++) {
                if (j == deleteColumn) {
                    continue;
                }

                newArray[newRow][newColumn] = array[i][j];
                newColumn++;
            }

            newRow++;
        }

        System.out.println("Массив после удаления строки и столбца:");

        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < columns - 1; j++) {
                System.out.print(newArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}