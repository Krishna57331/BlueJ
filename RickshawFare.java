import java.util.Scanner;
public class RickshawFare
{
    public static void main(String[] args){
        System.out.print('\u000C');
        Scanner fare=new Scanner(System.in);
        Scanner line=new Scanner(System.in);
        
        int base=10; //Base price
        int perKm=20; //Rate per Km
        int perMin=2; //Rate per Minute
        double discount=0.15; //Discount Rate
        double surcharge=0.20; //Surcharge Rate
        double f=0;
        double finalFare=0;
        
        System.out.println("Enter the distance travelled in Kilometer.");
        double d=fare.nextDouble(); //Input distance in Km
        double pKm=d*perKm; //Calculate fare of distance travelled
        
        System.out.println("Enter the time taken to reach destination in minutes.");
        double m=fare.nextDouble(); //Input time in Minute
        double pMin=m*perMin; //Calculate fare of minutes spents
        
        double firstFare=base+pKm+pMin; //Sum of the above fares
        
        System.out.println("Is the customer a local?(Yes/No)");
        String l=line.nextLine(); //Input Response
        
        System.out.println("Is the travel during night?(Yes/No)");
        String t=line.nextLine(); //Input Response
        
        f=(l.equals("Yes") && d>=5)? firstFare-(discount*firstFare) : firstFare; //Fare calculation to provide discount or not
        finalFare=(t.equals("Yes"))? f+(surcharge*f) : f; //Fare calculation to provide surcharge or not
        
        System.out.println("The total fare is Rs."+finalFare); //Displays final fare
    }
}