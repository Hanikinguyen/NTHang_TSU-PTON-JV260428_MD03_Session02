import java.util.Scanner;

public class Ex09 {

    // Hàm kiểm tra số Armstrong
    public static boolean isArmstrong(int number) {
        // Trường hợp số 0
        if (number == 0) {
            return true;
        }

        // Tính số chữ số
        int temp = number;
        int k = 0;

        while (temp > 0) {
            k++;
            temp /= 10;
        }

        // Tính tổng lũy thừa bậc k của từng chữ số
        temp = number;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, k);
            temp /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N;

        // Nhập N cho đến khi hợp lệ
        while (true) {
            System.out.print("Nhập N: ");
            N = sc.nextInt();

            if (N > 0) {
                break;
            }

            System.out.println("Số nhập vào không hợp lệ");
        }

        // In các số Armstrong từ 0 đến N
        System.out.println("Các số Armstrong từ 0 đến " + N + ":");

        for (int i = 0; i <= N; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}