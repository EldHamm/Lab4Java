package lr4;

import java.util.Scanner;

public class Task8 {

    public static String getEncryptString(String text, int shift) {
        char[] chars = text.toCharArray();
        char[] result = new char[chars.length];

        for (int i = 0; i < chars.length; i++) {
            result[i] = (char) (chars[i] + shift);
        }

        return new String(result);
    }

    public static String getDecryptString(String text, int shift) {
        char[] chars = text.toCharArray();
        char[] result = new char[chars.length];

        for (int i = 0; i < chars.length; i++) {
            result[i] = (char) (chars[i] - shift);
        }

        return new String(result);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования:");
        String text = in.nextLine();

        System.out.println("Введите ключ:");
        int shift = in.nextInt();
        in.nextLine();

        String encrypted = getEncryptString(text, shift);

        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        String answer = in.nextLine();

        if (answer.equals("y")) {
            String decrypted = getDecryptString(encrypted, shift);
            System.out.println("Текст после обратного преобразования: " + decrypted);
        } else if (answer.equals("n")) {
            System.out.println("До свидания!");
        } else {
            System.out.println("Введите корректный ответ");
        }

        in.close();
    }
}