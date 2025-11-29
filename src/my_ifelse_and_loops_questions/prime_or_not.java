package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class prime_or_not {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        boolean isprime = true;
        if (n <= 1) {
            isprime=false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isprime = false;
                    break;
                }
            }
        }
        if (isprime) {
                    System.out.println(n + "number is prime ");
                } else {
                    System.out.println(n + "number is composite");
                }


            }
        }




