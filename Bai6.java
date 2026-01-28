package Assignment7;

import java.util.Scanner;

public class Bai6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = scanner.nextLine();

        System.out.print("Tu can thay: ");
        String oldWord = scanner.nextLine();

        System.out.print("Tu thay the: ");
        String newWord = scanner.nextLine();

        s = s.replace(oldWord, newWord);

        System.out.println("Ket qua: " + s);
    }
}
