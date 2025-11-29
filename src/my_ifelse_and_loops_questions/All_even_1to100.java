package my_ifelse_and_loops_questions;

public class All_even_1to100 {
    public static void main(String[] args) {
        for (int i=2;i<=100;i++){
            if (i==2) continue;

            if (i%2==0) System.out.print(i);

        }

    }
}
