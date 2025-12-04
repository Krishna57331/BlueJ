
/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class Calculator
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner num=new Scanner(System.in);
        System.out.println("Enter First number:");
        int a=num.nextInt();
        System.out.println("Enter Second number:");
        int b=num.nextInt();
        num.close();
        System.out.println("First number: "+a);
        System.out.println("Second number: "+b);
    }
}