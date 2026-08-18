import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so nguyen N: ");
        int n = sc.nextInt();

        // Nếu n âm thì chuyển thành số dương
        if (n < 0) {
            n = -n;
        }

        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }

        System.out.println("Tong cac chu so = " + sum);

        sc.close();
    }
}
