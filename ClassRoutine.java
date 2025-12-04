
/**
 * Write a description of class ClassRoutine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class ClassRoutine
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner R=new Scanner(System.in);
        System.out.println("Enter the day to view your routine excluding Saturday.");
        String Day=R.nextLine();
        switch(Day){
            case "Sunday":
                System.out.println("07:30 AM - 09:00 AM : Logic and Problem Solving : LT02- Annapurna");
                System.out.println("10:00 AM - 11:30 AM : Introduction to Information Systems : LT01- Machhapuchhre");
                break;
            case "Monday":
                System.out.println("07:00 AM - 08:30 AM : Programming : LT02- Annapurna");
                System.out.println("09:30 AM - 11:00 AM :Computer Hardware & Software Architectures : LT02- Annapurna");
                break;
            case "Tuesday":
                System.out.println("09:00 AM - 10:30 AM : Computer Hardware & Software Architectures : SR07- Kapuche");
                System.out.println("11:30 AM - 01:00 PM : Programming : SR03- Rara");
                break;
            case "Wednesday":
                System.out.println("07:00 AM - 08:30 AM : Logic and Problem Solving : SR02- Begnas");
                System.out.println("09:30 AM - 11:00 AM : Introduction to Information Systems : SR03- Rara");
                break;
            case "Thursday":
                System.out.println("11:00 AM - 12:30 PM : Programming : SR06- Dhaulagiri");
                System.out.println("01:30 PM - 03:00 PM : Computer Hardware & Software Architectures : Lab03- Open Access Lab");
                break;
            case "Friday":
                System.out.println("07:30 AM - 09:00 AM : Logic and Problem Solving : SR03- Rara");
                System.out.println("10:00 AM - 11:30 AM : Introduction to Information Systems : SR01- Fewa");
                break;
            default: System.out.println("Invalid input");
        }
    }
}