package Assignment7;

import java.util.Scanner;

public class Bai4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi: ");
        String s = sc.nextLine();

        s = s.trim().replaceAll("\\s+", " ");

        System.out.println("Ket qua: \"" + s + "\"");
    }
}
