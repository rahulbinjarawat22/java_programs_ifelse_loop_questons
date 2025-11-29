package my_ifelse_and_loops_questions;

import java.util.Scanner;

public class profit_loss_ques {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enterthe cost price");
        double cp=sc.nextDouble();
        System.out.println("enter the selling price");
        double sp=sc.nextDouble();
        double profit=sp-cp;
        if (sp>cp){
           // System.out.print("you have profit of ruppes-");
            System.out.println(profit);
            double profit_percentage=(profit/cp)*100;
            System.out.println("you are in profit of "+profit+"with gained of"+profit_percentage+"%");
        }
//            else if(sp==cp) {
//                System.out.println("you have no profit and also have a no loss");


         else if (sp<cp) {
          //  System.out.print("you are in loss of ruppes-");
            double loss=cp-sp;
            double loss_percentage=(loss/cp)*100;
            System.out.println("you are in loss of "+loss+"with the percentage of"+loss_percentage+"%");

         //   System.out.println(loss);

        }
         else {
            System.out.println("no loss no profit");
        }
            sc.close();
    }
}
