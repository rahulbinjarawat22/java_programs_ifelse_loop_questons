package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class GP_print_nth {
    public static void main(String[] args) {
        //Gp=1,2,4,8 upto n
        Scanner sc=new Scanner(System.in);
        System.out.println("enter nth term");
        int n=sc.nextInt();
        int a=1;
        int r=2;
        double nth_term=a*Math.pow(r,n-1);
        for (int i=a;i<=nth_term;i=i+i){


            System.out.println(i);
        }
    }
}

