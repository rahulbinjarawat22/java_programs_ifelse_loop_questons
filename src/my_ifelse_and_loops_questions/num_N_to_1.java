package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class num_N_to_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int num=sc.nextInt();
        for(int i=num;i>=1;i--){
            System.out.println(i);

        }
    }
}
