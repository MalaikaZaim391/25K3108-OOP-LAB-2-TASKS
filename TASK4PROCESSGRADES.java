package LAB2TASKS;

import java.util.Scanner;

public class TASK4PROCESSGRADES {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        double avg, sum = 0;
        int fail_count = 0, pass_count = 0;
        System.out.print("Enter the number of students\nfor whom you wish " +
                "to process grades: ");
        int num = s.nextInt();
        for (int i = 1; i<=num; i++){
            System.out.print("Enter marks for Student " + i + ": ");
            double marks = s.nextDouble();
            if (marks<0 || marks>100){
                System.out.println("Invalid Marks. Input Failed. Try Again");
                continue;
            }
            sum+=marks;
            if (marks>59){
                pass_count++;
            }else {
                fail_count++;
            }
        }
        avg = sum/num;
        System.out.println("\n\tNumber of Students = " + num);
        System.out.println("\tAverage Marks = " + avg);
        System.out.println("\tNo of Students who passed = " + pass_count);
        System.out.println("\tNo of Students who failed = " + fail_count);

    }
}
