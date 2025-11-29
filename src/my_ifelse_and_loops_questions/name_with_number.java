package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class name_with_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a positive integer");
        int number=sc.nextInt();
        if (number%5==0) System.out.println("riya");
        if (number%3==0) System.out.println("bana");
        if (number%5==0&&number%3==0) System.out.println("rahul");
        if (number%5==0||number%3==0) System.out.println("manisha");
       // else System.out.println("no match please try again");
        if (number % 5 != 0 && number % 3 != 0)
            System.out.println("no match please try again");
    }
}
