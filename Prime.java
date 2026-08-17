import java.util.Scanner;

class Prime {
    public static void main(String[] args) {
        int n, i, j;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the numbers:");
        for (i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Prime numbers in the array:");
        for (i = 0; i < n; i++) {
            int count = 0;

            for (j = 1; j <= a[i]; j++) {
                if (a[i] % j == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(a[i]);
            }
        }
    }
}
