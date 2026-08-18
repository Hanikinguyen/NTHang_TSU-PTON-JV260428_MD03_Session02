import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap canh a: ");
        int a = sc.nextInt();

        System.out.print("Nhap canh b: ");
        int b = sc.nextInt();

        System.out.print("Nhap canh c: ");
        int c = sc.nextInt();

        // Kiểm tra 3 cạnh có phải số dương hay không
        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Ba canh khong tao thanh tam giac.");
        }

        // Kiểm tra điều kiện tạo thành tam giác
        else if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Ba canh khong tao thanh tam giac.");
        }

        // Nếu hợp lệ thì phân loại
        else if (a == b && b == c) {
            System.out.println("Tam giac deu");
        }

        else if (a == b || a == c || b == c) {
            System.out.println("Tam giac can");
        }

        else if (a * a + b * b == c * c
                || a * a + c * c == b * b
                || b * b + c * c == a * a) {
            System.out.println("Tam giac vuong");
        }

        else {
            System.out.println("Tam giac thuong");
        }

        sc.close();
    }
}