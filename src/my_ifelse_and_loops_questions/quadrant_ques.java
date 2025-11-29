package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class quadrant_ques {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("please enter x point");
        double x=sc.nextDouble();
        System.out.println("please enter y point");
        double y=sc.nextDouble();
        if (x==0&&y==0){
            System.out.println("points are in origin");
        } else if (y==0) {
            System.out.println("it is on x axis");
        } else if (x==0) {
            System.out.println("it is on y axis");

        } else if  (x>0&&y>0){
            System.out.println("it is an 1st quadrant");
        } else if (x<0&&y>0) {
            System.out.println("it is an second quadrant");

        } else if (x<0&&y<0) {
            System.out.println("it is an 3rd quadrant");
        } else if (x>0&&y<0) {
            System.out.println("it is an fourth quadrant");

        }
    }
}
