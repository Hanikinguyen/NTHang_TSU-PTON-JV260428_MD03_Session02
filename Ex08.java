import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so tu 100 den 999: ");
        int number = sc.nextInt();

        if (number < 100 || number > 999) {
            System.out.println("So nhap vao khong hop le");
        } else {

            int hundreds = number / 100;
            int tens = (number / 10) % 10;
            int units = number % 10;

            String hundredText = "";
            String tensText = "";
            String unitsText = "";

            switch (hundreds) {
                case 1:
                    hundredText = "Mot tram";
                    break;
                case 2:
                    hundredText = "Hai tram";
                    break;
                case 3:
                    hundredText = "Ba tram";
                    break;
                case 4:
                    hundredText = "Bon tram";
                    break;
                case 5:
                    hundredText = "Nam tram";
                    break;
                case 6:
                    hundredText = "Sau tram";
                    break;
                case 7:
                    hundredText = "Bay tram";
                    break;
                case 8:
                    hundredText = "Tam tram";
                    break;
                case 9:
                    hundredText = "Chin tram";
                    break;
            }

            switch (tens) {
                case 0:
                    if (units != 0) {
                        tensText = " linh";
                    }
                    break;
                case 1:
                    tensText = " muoi";
                    break;
                case 2:
                    tensText = " hai muoi";
                    break;
                case 3:
                    tensText = " ba muoi";
                    break;
                case 4:
                    tensText = " bon muoi";
                    break;
                case 5:
                    tensText = " nam muoi";
                    break;
                case 6:
                    tensText = " sau muoi";
                    break;
                case 7:
                    tensText = " bay muoi";
                    break;
                case 8:
                    tensText = " tam muoi";
                    break;
                case 9:
                    tensText = " chin muoi";
                    break;
            }

            switch (units) {
                case 0:
                    unitsText = "";
                    break;
                case 1:
                    unitsText = " mot";
                    break;
                case 2:
                    unitsText = " hai";
                    break;
                case 3:
                    unitsText = " ba";
                    break;
                case 4:
                    unitsText = " bon";
                    break;
                case 5:
                    unitsText = " nam";
                    break;
                case 6:
                    unitsText = " sau";
                    break;
                case 7:
                    unitsText = " bay";
                    break;
                case 8:
                    unitsText = " tam";
                    break;
                case 9:
                    unitsText = " chin";
                    break;
            }

            System.out.println(hundredText + tensText + unitsText);
        }

        sc.close();
    }
}
