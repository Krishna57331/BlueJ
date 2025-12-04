
/**
 * Write a description of class OddEven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class OddEven
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner i=new Scanner(System.in);
        System.out.println("Enter a number.");
        int a=i.nextInt();
        if (a%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}