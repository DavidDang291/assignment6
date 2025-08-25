
package Assignment6;

import java.util.Scanner;

public class inso {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chieu cao h: ");
        int h = scanner.nextInt();
        if (h <= 0) {
            System.out.print("LOI: Vui Long Nhap Chieu Cao Lon Hon 0 ");
        } else {
            for (int i = 1; i <= h; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(j);
                }
                System.out.println();
            }
        }
    }
}