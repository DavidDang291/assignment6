package Assignment6;

import java.util.Scanner;

public class bangcuuchuong {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so nguyen: ");
        int x = scanner.nextInt();
        int tich = 0;
        if (2 > x || x > 9) {
            System.out.print("Loi: Vui long nhap tu 2-9 ");
        } else {
            for (int i = 1; i <= 10; i++) {
                tich = i * x;
                System.out.println(x + "*" + i + "=" + tich);
            }

        }

    }
}
