package LAB2TASKS;

import java.util.Scanner;

public class TASK3TABLE {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = s.nextInt();
        System.out.println("\tTable of " + num + " upto 10");
        for (int i = 1; i < 11; i++){
            System.out.println("\t\t" + num + " x " + i + " = " + (num*i));

        }
    }
}
