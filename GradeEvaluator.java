import java.util.Scanner;

/**
 * Write a description of class GradeEvaluator here.
 *
 * @author Sushov
 * @version v1.0
 */
public class GradeEvaluator
{
    public static void main(String[] args){    
    //Grade evaluation
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter your percentage = ");
        int percentage = scan.nextInt();
        
        String grade = (percentage >= 40)? "pass" : "fail" ;
        System.out.println(grade);
    }
}