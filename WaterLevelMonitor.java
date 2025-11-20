import java.util.Scanner;

/**
 * Water Level monitoring
 *
 * @author Sushov
 * @version v1.0
 */
public class WaterLevelMonitor
{
    public static void main(String[] args){
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter the water level:");
    
    int Level = scan.nextInt();
    String Warning = (Level>=1000)? "WARNING!! Water has reached 1000L or more" : "Status: Normal";
    
    System.out.println(Warning);
        
    }
}