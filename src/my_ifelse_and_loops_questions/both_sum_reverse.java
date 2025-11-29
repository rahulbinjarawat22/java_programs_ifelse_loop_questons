package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class both_sum_reverse {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int sum =0;
        int r=0;
        while (n!=0){
            int digit=n%10;
            sum=sum+digit;
            r=r*10+digit;
            n=n/10;
        }
        System.out.println(sum);
        System.out.println(r);
    }
}
