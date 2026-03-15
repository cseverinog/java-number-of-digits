import java.util.Scanner;

public class Main {
    public static int numberOfDigits(long n) {
        if (n == 0) return 1;
        n = Math.abs(n);
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        System.out.println(numberOfDigits(n));
        sc.close();
    }
}
