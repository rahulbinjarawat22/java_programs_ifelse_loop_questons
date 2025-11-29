package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class sides_of_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("input first side of triangle");
        int side1=sc.nextInt();
        System.out.println("enter second side of triangle");
        int side2 =sc.nextInt();
        System.out.println("input third side of triangle");
        int side3 =sc.nextInt();
        if (side1+side2>side3&&side2+side3>side1&&side1+side3>side2) System.out.println("this is triangles side ");
        else System.out.println("this sides are not triangle sides ");
    }
}
