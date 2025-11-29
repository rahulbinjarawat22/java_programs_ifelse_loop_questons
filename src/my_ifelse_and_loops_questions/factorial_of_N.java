package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class factorial_of_N {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int n =sc.nextInt();
        int factorial=1;
        while (n!=0){
            factorial=factorial*n;
            n=n-1;
        }
        System.out.println(factorial);
    }
}
