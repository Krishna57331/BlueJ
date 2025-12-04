
/**
 * Write a description of class CinemaTicket here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class CinemaTicket
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner t=new Scanner(System.in);
        int base=0;
        int p=0;
        double ip=0;
        double fp=0;
        System.out.println("Enter age group.(Child/Adult/Senior)");
        String age=t.nextLine();
        System.out.println("Enter the language of the movie. (Nepali/English/Hindi)");
        String lang=t.nextLine();
        System.out.println("Is the customer a student?(Yes/No)");
        String std=t.nextLine();
        System.out.println("Is it a festival time period?(Yes/No)");
        String fest=t.nextLine();
        switch(age){
            case "Child":
                base=150;
                break;
            case "Adult":
                base=250;
                break;
            case "Senior":
                base=200;
                break;
            default: System.out.println("Invalid input");
        }
        if(lang.equals("Hindi")){
            p=base+50;
        }
        else if(lang.equals("English")){
            p=base+100;
        }
        else if(lang.equals("Nepali")){
            p=base;
        }
        else{
            System.out.println("Invalid language");
        }
        if(std.equals("Yes")){
            ip=p-(0.2*p);
        }
        else{
            ip=p;
        }
        if(fest.equals("Yes")){
            fp=ip-(0.15*ip);
        }
        else{
            fp=ip;
        }
        System.out.println("The ticket price is "+fp);
    }
}