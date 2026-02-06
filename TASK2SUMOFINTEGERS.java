package LAB2TASKS;

import java.util.Scanner;

public class TASK2SUMOFINTEGERS {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int even_sum = 0, odd_sum = 0;
        while(true){
            System.out.print("Enter integer between 1 to 100. Enter 0 to stop: ");
            int num = s.nextInt();
            if (num == 0){
                break;
            }
            if(num<0 || num>100){
                System.out.println("Number Invalid. Try again.");
                continue;
            }
            if (num % 2 == 0){
                even_sum+=num;
            } else {
                odd_sum+=num;
            }
        }
        System.out.println("\nSum of Even = " + even_sum);
        System.out.println("Sum of Odd = " + odd_sum);

    }
}




