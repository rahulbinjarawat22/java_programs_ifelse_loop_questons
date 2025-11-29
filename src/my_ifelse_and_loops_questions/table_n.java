package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class table_n {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the input");
        int number = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            int table = i * number;
            System.out.println(i+"*"+number+"="+table);
        }
//        for (int i=number;i<=number*10;i=i++){
//            System.out.println(i*5);
//        }

    }
}




