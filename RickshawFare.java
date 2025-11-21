import java.util.Scanner;

/**
 * a local rickshaw service
 *
 * @author Sushov
 * @version v1.0
 */
public class RickshawFare
{
    public static void main(String[] args){
    
        Scanner scan = new Scanner(System.in);
        System.out.println("How far are you travelling?");
        int distance = scan.nextInt(); 
        
        System.out.println("How long will it take?");
        int time = scan.nextInt();
        
        scan.nextLine(); 
        
        System.out.println("You are a local customer."); 
        boolean local = scan.nextBoolean();
        
        System.out.println("This is night time");
        boolean night = scan.nextBoolean();
        
        int kilocharge = (distance >= 1)? (30 * distance) : 20; 
        //charge per kilometer = Rs.30
        //base fare = Rs. 20
        
        int minutecharge = time * 5; //charge per minute = Rs.5
        
        int charge = kilocharge + minutecharge;
        
        float discount = (local == true)? 20 : 0;
        float nightcharge = (night == true)? 30 : 0;
        
        //discounts for local and night surcharge
        float discountamount = (discount/100) * charge; 
        float afterdiscount = charge - discountamount;
        
        float total = afterdiscount + nightcharge; //total rickshaw fee
        
        System.out.println("Your total fee is Rs." + total);
        
    }
}