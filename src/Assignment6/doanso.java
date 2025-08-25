
package Assignment6;

import java.util.Random;
import java.util.Scanner;

public class doanso {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int x;
        Random random = new Random();
        int y = random.nextInt(100) + 1;
        do {
            System.out.print("Xin moi doan so: ");
            x = scanner.nextInt();
            System.out.println("Ban nhap: "+x);
            if (x > y) {
                System.out.println("So ban doan lon hon so bi mat ! ");
            } else if (x < y) {
                System.out.println("So ban doan nho hon so bi mat ! ");
            } else {
                System.out.println("Chuc mung ban da doan dung !!! ");

            }

        } while (x != y);
    }
}
