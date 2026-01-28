package Assignment7;

import java.util.Scanner;

public class Bai3 {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = scanner.nextLine();
        String reverse = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reverse += s.charAt(i);
        }
        System.out.println("Chuoi dao nguoc: " + reverse);
    }
}
