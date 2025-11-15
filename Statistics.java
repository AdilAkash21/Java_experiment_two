public class Statistics {
    public static void main(String[] args) {
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Enter number of integers (N): ");
        int N = input.nextInt();

        if (N <= 0) {
            System.out.println("Error: N must be positive.");
            return;
        }

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = input.nextInt();

            if (num < min) min = num;
            if (num > max) max = num;
            sum += num;
        }

        double avg = (double) sum / N;

        System.out.printf("Min: %d%n", min);
        System.out.printf("Max: %d%n", max);
        System.out.printf("Average: %.2f%n", avg);

        input.close();
    }
}
