import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so nguyen duong N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("So nhap vao khong hop le");
        } else {
            int sum = 0;

            for (int i = 1; i <= n; i++) {
                sum = sum + i;
            }

            System.out.println("Tong tu 1 den " + n + " = " + sum);
        }

        sc.close();
    }
}
