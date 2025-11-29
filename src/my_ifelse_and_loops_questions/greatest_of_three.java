package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class greatest_of_three {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter number 1");
        int x=sc.nextInt();
        System.out.println("enter second number");
        int y=sc.nextInt();
        System.out.println("enter third number");
        int z=sc.nextInt();
        if (x==y&&y==z){
            System.out.println("numbers are equal");
        }
        else if (x>=y&&x>=z){
            System.out.println("first number is gretest");
        }
        else if (y>=x&&y>=z) {
            System.out.println("second number is gretest");
        }
        else {
            System.out.println("third number is gretest");

        }

        }

    }

