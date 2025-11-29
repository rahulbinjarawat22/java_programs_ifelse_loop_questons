package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class Reverse_of_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        int r = 0;
        while (n != 0) {
            int digit = n % 10;     // extract last digit
            r = r * 10 + digit;     // add it to reversed number
            n = n / 10;             // remove last digit
        }

        System.out.println(r);
    }
}
