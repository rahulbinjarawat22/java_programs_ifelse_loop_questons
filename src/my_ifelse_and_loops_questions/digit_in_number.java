package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class digit_in_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        if (n==0) n=6;
        int count=0;
        while (n!=0){
            n=n/10;
            count++;
        }
        System.out.println(count);

    }
}
