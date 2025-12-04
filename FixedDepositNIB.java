
/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class FixedDepositNIB
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner am=new Scanner(System.in);
        Scanner q=new Scanner(System.in);
        double rate= 12;
        double fee=0.5;
        String con="";
        do{
            System.out.println("Enter principle amount.");
            int p=am.nextInt();
            System.out.println("Enter time in years.");
            int t=am.nextInt();
            if(p>0 && p<5000 && t<=5 && t<0){
                double a=p*(1+(rate/12))^(12*t);
            }
        }while(con.equals("Y"));
    }
}