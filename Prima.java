import java.util.Scanner;

public class Prima {
    public static void main(String[] args) {
        int inputNum;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukan angka : ");
        inputNum = scanner.nextInt();

        if (isPrime(inputNum)) {
            System.out.println("Angka " + inputNum + " adalah angka prima.");
        } else {
            System.out.println("Angka " + inputNum + " adalah bukan angka prima.");
        }
        scanner.close();
    }

    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
