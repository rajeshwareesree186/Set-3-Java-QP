package Day8Task.Set3Java;

import java.util.Scanner;

public class Divide5and11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int a = sc.nextInt();


        if(a % 5 == 0 && a % 11 == 0){
            System.out.println(a + "\n is divided into 5 and 11!");
        }else{
            System.out.println(a + "\n is not divided into 5 and 11!");
        }
    }
}
