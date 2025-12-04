
/**
 * Write a description of class IncomeTax here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class IncomeTax
{
    public static void main(String[]  args){
        System.out.print('\u000C');
        Scanner in=new Scanner(System.in);
        double tax=0;
        int r;
        System.out.println("Enter your income.");
        int inc=in.nextInt();
        if(inc>0 && inc<=500000){
            tax=0.01*inc;
        }
        else if(inc>500000 && inc<=700000){
            r=inc-500000;
            tax=5000+(0.1*r);
        }
        else if(inc>700000 && inc<=1000000){
            r=inc-700000;
            tax=5000+20000+(0.2*r);
        }
        else if(inc>1000000 && inc<=2000000){
            r=inc-1000000;
            tax=5000+20000+15000+(0.3*r);
        }
        else if(inc>2000000 && inc<=5000000){
            r=inc-2000000;
            tax=5000+20000+15000+300000+(0.36*r);
        }
        else if(inc>5000000){
            r=inc-5000000;
            tax=5000+20000+15000+300000+1080000+(0.39*r);
        }
        System.out.println("Your income tax is "+tax);
    }
}