package lr4;

public class Example1 {

    public static void main(String[] args) {
        int height = 10;
        int width = 15;

        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= width; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}