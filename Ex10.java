import java.util.HashSet;
import java.util.Scanner;

public class Ex10 {

    // Hàm tính tổng bình phương các chữ số
    public static int sumOfSquares(int number) {
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += digit * digit;
            number /= 10;
        }

        return sum;
    }

    // Hàm kiểm tra số Happy
    public static boolean isHappy(int number) {
        HashSet<Integer> seen = new HashSet<>();

        while (number != 1) {

            // Nếu số đã xuất hiện trước đó -> bị lặp
            if (seen.contains(number)) {
                return false;
            }

            // Lưu số hiện tại
            seen.add(number);

            // Tính tổng bình phương các chữ số
            number = sumOfSquares(number);
        }

        return true;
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

        // Duyệt từ 1 đến N
        System.out.println("Các số Happy từ 1 đến " + N + ":");

        for (int i = 1; i <= N; i++) {
            if (isHappy(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
