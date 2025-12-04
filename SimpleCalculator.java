
/**
 * Write a description of class SimpleCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class SimpleCalculator
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner num=new Scanner(System.in);
        Scanner q=new Scanner(System.in);
        System.out.println("Enter first number.");
        int a=num.nextInt();
        System.out.println("Enter second number.");
        int b=num.nextInt();
        String con="";
        do{
            System.out.println("Enter your chosen arthimetic operation.(+,-,*,/)");
            String arth=q.nextLine();
            switch(arth){
                case "+":
                    int sum=a+b;
                    System.out.println("The sum is "+sum);
                    break;
                case "-":
                    int sub=a-b;
                    System.out.println("The difference is "+sub);
                    break;
                case "*":
                    int pro=a*b;
                    System.out.println("The product is "+pro);
                    break;
                case "/":
                    double div=a/b;
                    System.out.println("The division is "+div);
                    break;
                default: System.out.println("Invalid operation");
            }
            System.out.println("Do you wish to continue?(Y/N)");
            con=q.nextLine();
        }while(con.equals("Y"));
    }
}