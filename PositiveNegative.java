
/**
 * Write a description of class PositiveNegative here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class PositiveNegative
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner num=new Scanner(System.in);
        System.out.println("Enter a number.");
        double n=num.nextDouble();
        if(n>0){
            System.out.println("Positive");
        }
        else if(n<0){
            System.out.println("Negative");
        }
        else{
            System.out.println("Zero");
        }
    }
}