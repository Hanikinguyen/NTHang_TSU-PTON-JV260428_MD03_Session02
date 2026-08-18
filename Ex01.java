import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so nguyen n: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("So khong phai chan cung khong phai le");
        } else if (n % 2 == 0) {
            System.out.println("So " + n + " la so chan");
        } else {
            System.out.println("So " + n + " la so le");
        }

        sc.close();
    }
}