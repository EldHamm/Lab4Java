package lr4;

public class Task1 {

    public static void main(String[] args) {
        int height = 11;
        int width = 23;

        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= width; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}