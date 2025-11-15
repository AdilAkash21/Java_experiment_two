public class Prime_Range {
    public static void main(String[] args) {
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Enter L: ");
        int L = input.nextInt();
        System.out.print("Enter R: ");
        int R = input.nextInt();

        if (L > R) {
            System.out.println("Error: L must be less than or equal to R.");
            return;
        }

        System.out.println("Prime numbers between " + L + " and " + R + ":");
        for (int i = L; i <= R; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        input.close();
    }

    public static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }
}
