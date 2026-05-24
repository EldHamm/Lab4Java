package lr4;

public class Task7 {

    public static void main(String[] args) {
        int rows = 7;
        int columns = 8;

        int[][] array = new int[rows][columns];

        int value = 1;

        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < columns; j++) {
                    array[i][j] = value;
                    value++;
                }
            } else {
                for (int j = columns - 1; j >= 0; j--) {
                    array[i][j] = value;
                    value++;
                }
            }
        }

        System.out.println("Массив, заполненный змейкой:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }
}