
package Assignment6;

import java.util.Scanner;
public class digit {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.print("Nhap so nguyen duong: ");
        int N=scanner.nextInt();
        int sum =0;
        if (N<0){
            System.out.print("LOI: vui long nhap so nguyen duong ! ");
        } else {
            while (N>0){
                int digit=N%10; 
                sum=sum+digit;
                N=N/10;
            }
             System.out.println("Tong cac chu so la: "+sum);
        }
    }
}
