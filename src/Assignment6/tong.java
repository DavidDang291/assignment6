
package Assignment6;

import java.util.Scanner;

public class tong {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so nguyen duong N: ");
        int N = scanner.nextInt();
        int sum = 0;
        if (N <= 0) {
            System.out.print("LOI: N phai lon hon 0: ");
        } else {
            for (int i = 1; i <= N; i++) {
                sum = sum + i;
            }
            System.out.println("Tong tu i den N la: " + sum);
        }
    }

}
