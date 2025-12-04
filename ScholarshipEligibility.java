
/**
 * Write a description of class ScholarshipEligibility here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class ScholarshipEligibility
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner s=new Scanner(System.in);
        System.out.println("Enter gpa.(0.0 to 4.0)");
        double gpa=s.nextDouble();
        System.out.println("Enter attendance rate.(0% to 100%)");
        double attend=s.nextDouble();
        System.out.println("Enter attitude score.(1-10)");
        int atti=s.nextInt();
        if (gpa>=0.0 && gpa<=4.0 && attend>=0 && attend<=100 && atti>=1 && atti<=10){
            if(gpa>=3.2 && attend>=80 && atti<5){
                System.out.println("The student is eligible for scholarship.");
            }
            else{
                System.out.println("The student is not eligible for scholarship.");
            }
        }
        else{
            System.out.println("Please enter the values within the acceptable range.");
        }
    }
}