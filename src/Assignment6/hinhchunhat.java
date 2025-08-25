package Assignment6;

import java.util.Scanner;

public class hinhchunhat {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap chieu cao h: ");
        int h = scanner.nextInt();
        System.out.print("nhap chieu rong: ");
        int r = scanner.nextInt();
        for (int i = 1; i <= h; i++) {
            for (int j = 1; j <= r; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}