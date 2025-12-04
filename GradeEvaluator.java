
/**
 * Write a description of class GradeEvaluator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class GradeEvaluator
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner grade=new Scanner(System.in);
        System.out.println("Enter your grade:");
        float g=grade.nextFloat();
        var status=(g>=40)? "You have passed." : "You have failed";
        System.out.print(status);
    }
}