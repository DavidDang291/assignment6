package Assignment6;

import java.util.Scanner;

public class tbcong {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x;
        int sum = 0;
        int count = 0;

        do {
            System.out.print("Nhap mot so (nhap 0 de dung): ");
            x = scanner.nextInt();

            if (x != 0) {
                sum += x;
                count++;
            }

        } while (x != 0);

        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("Trung binh cong la: " + average);
        } else {
            System.out.println("Khong co so nao duoc nhap.");
        }

        
    }
}
