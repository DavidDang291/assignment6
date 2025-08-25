
package Assignment6;

import java.util.Scanner;

public class giaithua {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so nguyen duong N: ");
        int N = scanner.nextInt();
        int factorial = 1;
        if (N <= 0) {
            System.out.print("LOI: Vui Long Nhap N Lon Hon 0 ");
        } else {
            for (int i = 1; i <= N; i++) {
                System.out.println(i + "*" + N + "=" + (factorial = factorial * i));
            }
            System.out.println("Giai thua cua N la:" + N + "!=" + factorial);
        }

    }
}
