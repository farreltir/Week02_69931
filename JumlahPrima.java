import java.util.Scanner;

public class JumlahPrima {
    public static void main(String[] args) {
        int lowNumber;
        int highNumber;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukan nilai terkecil : ");
        lowNumber = scanner.nextInt();
        System.out.print("Masukan nilai terbesar : ");
        highNumber = scanner.nextInt();

        int sumOfPrimes = 0;
        for (int num = lowNumber; num <= highNumber; num++) {
            if (isPrime(num)) {
                sumOfPrimes += num;
            }
        }

        System.out.println("Jumlah dari semua nilai prima dari " + lowNumber + " sampai " + highNumber + " adalah: "
                + sumOfPrimes);
        scanner.close();
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
