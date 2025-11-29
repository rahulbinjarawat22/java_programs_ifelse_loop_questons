package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class check_04_digitnum {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter positive interger");
        double number=sc.nextDouble();
        if (number>999&&number<100000) System.out.println("it is A FOUR DIGIT number");
        else System.out.println("not a four digit number");

    }
}
