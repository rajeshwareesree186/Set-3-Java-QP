package Day8Task.Set3Java;

import java.util.Scanner;

public class PrintNnumberValues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N Number:");
        int a = sc.nextInt();

        int i = 1;

        do { 
            System.out.println(i);
            i++;
        } while (i <= a);
    }
}
