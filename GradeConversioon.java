
/**
 * Write a description of class GradeConversioon here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class GradeConversioon
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner g=new Scanner(System.in);
        System.out.println("Enter your Gpa.");
        double gpa=g.nextDouble();
        if (gpa>3.6 && gpa<=4.0){
            System.out.println("A+");
        }
        else if (gpa>3.2 && gpa<=3.6){
            System.out.println("A");
        }
        else if (gpa>2.8 && gpa<=3.2){
            System.out.println("B+");
        }
        else if (gpa>2.4 && gpa<=2.8){
            System.out.println("B");
        }
        else if (gpa>2 && gpa<=2.4){
            System.out.println("C+");
        }
        else if (gpa>1.6 && gpa<=2){
            System.out.println("C");
        }
        else if (gpa>1.2 && gpa<=1.6){
            System.out.println("D");
        }
        else if (gpa>=0.0 && gpa<=1.2){
            System.out.println("Non Graded");
        }
        else{
            System.out.println("Invalid input. The gpa must be between 0.0 to 4.0");
        }
    }
}