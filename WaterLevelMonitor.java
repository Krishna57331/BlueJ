
/**
 * Write a description of class WaterLevelMonitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WaterLevelMonitor
{
    public static void main(String[] args){
        System.out.print('\u000C');
        var lvl=100;
        System.out.println("Current Water level: "+lvl+" Liters");
        var status=(lvl>=1000)? "WARNING: Water level has reached 1000L or more!" : "Status: Normal";
        System.out.println(status);
    }
}