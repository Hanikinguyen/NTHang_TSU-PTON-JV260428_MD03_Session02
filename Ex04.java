import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int age = 0;

        while (age <= 0) {
            System.out.print("Nhap tuoi: ");
            String input = sc.nextLine();

            try {
                age = Integer.parseInt(input);

                if (age <= 0) {
                    System.out.println("Vui long nhap vao mot so nguyen va lon hon 0");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap vao mot so nguyen va lon hon 0");
            }
        }

        System.out.println("Tuoi cua ban la " + age + " !");

        sc.close();
    }
}