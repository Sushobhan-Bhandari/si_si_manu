
/**
 * Write a description of class _week3 here.
 *
 * @author Sushov
 * @version v1.0
 */
public class _week3
{
    int age; //instance variable
    static int qty; //static variable
    public static void main(String[] args){
        
        int n1 = 1 ; //local variable
        System.out.println(n1);
        //implicit typecasting
        long dt = n1;
        System.out.println(dt);
        
        //explicit typecasting
        double mt = 24.98;
        int itr = (int) mt;
        System.out.print(itr);
    
        //Finding min, max, size, and bytes
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.SIZE);
        System.out.println(Byte.BYTES);
        
        //Escape Sequence
        System.out.println("Hello\nWorld");
        System.out.println("Hamro\tNepal");
        System.out.println("He said \"Hi\" ");
        
        //Unicode escape
        System.out.println("\u2764");
    }
}