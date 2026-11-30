package Day8Task.Set3Java;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Sum:" + sum);
    }
}
