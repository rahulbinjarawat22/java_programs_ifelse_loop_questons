package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class find_all_factors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        if (n < 1) {
            System.out.println("this is negative number");
        } else {
            for (int i = 1; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    System.out.println(i);
                    if (i != n / i) System.out.println(n / i);
                }
            }


        }
    }
}
