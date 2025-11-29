package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class area_of_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the lenght of rectangle");
        double l=sc.nextDouble();
        System.out.println("enter the breath of reactangle");
        double b=sc.nextDouble();
//        double A=l*b;
//        double P = 2(l + b);


        if (l*b>2*(l*b)) System.out.println("yes area of rectangle is big from its perimeter");
        else System.out.println("your perimtere is big from your area");

        }

    }

