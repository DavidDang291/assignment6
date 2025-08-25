package Assignment6;

import java.util.Scanner;

public class tu1toi10 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        do {
            System.out.print("Nhap so tu 1 den 10: ");
            x = scanner.nextInt();
            if (x >= 1 && x <= 10) {
                System.out.println("Ban da nhap so: " + x);
            } else {
                System.out.println("So khong hop le, xin moi nhap lai !!!");
            }
        } while (x < 1 || x > 10);
    }
}
