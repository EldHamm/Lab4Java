package lr4;

public class Task3 {

    public static void main(String[] args) {
        int rows = 5;
        int columns = 8;

        int[][] array = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[i][j] = 2;
            }
        }

        System.out.println("Двумерный массив:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}