import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, sum=0, digit;
        System.out.print("Nhap vao so nguyen am hoac duong n:");
        number = sc.nextInt();
        if (number < 0) {
            number = -number;
        }

        while (number > 0) {
            digit = number % 10;
            number = number / 10;
            sum = sum + digit;
        }
        System.out.printf("tổng các chữ số của N: %d", sum);
    }
}