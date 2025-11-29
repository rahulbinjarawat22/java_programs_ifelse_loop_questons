package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class A_P {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the nth term number");
        int n=sc.nextInt();
        int a=2;
        int d=3;
        int Nterm =a+(n-1) *d;
        for (int i = a; i<=Nterm; i=i+d){
            System.out.print(i+" ");
        }
        sc.close();


        }
    }

