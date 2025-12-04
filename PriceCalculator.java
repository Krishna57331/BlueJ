
/**
 * Write a description of class PriceCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class PriceCalculator
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner p=new Scanner(System.in);
        Scanner c=new Scanner(System.in);
        double fp;
        System.out.println("Enter the Marked price of the item.");
        double mp=p.nextDouble();
        System.out.println("Enter the category of the item.(A/B/C/D)");
        String cata=c.nextLine();
        switch(cata){
            case "A":
                fp=mp-(mp*0.6);
                System.out.println("The final price is "+fp);
                break;
            case "B":
                fp=mp-(mp*0.4);
                System.out.println("The final price is "+fp);
                break;
            case "C":
                fp=mp-(mp*0.2);
                System.out.println("The final price is "+fp);
                break;
            case "D":
                fp=mp-(mp*0.1);
                System.out.println("The final price is "+fp);
                break;
            default: System.out.println("Invalid input");
        }
    }
}