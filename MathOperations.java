/**
 * Demonstrates all major operator types in java
 *
 * @author Sushov
 * @version v1.0
 */
public class MathOperations
{
    public static void main(String[] args){
   
        int a = 40, b = 6; //assignment
        int add = a + b; //arithmetic
        int sub = a - b;
        int multi = a * b;
        int div = a / b;
        int rem = a % b;
        
        System.out.println("add:" + add + "\nsub:" + sub + "\nmulti:" + multi + "\ndiv:" + div + "\nrem:" + rem);
        System.out.println("");
        
        //unary
        int c = ++a;
        System.out.println("a=" + a + "++a=" + c);
        
        int d = a++;
        System.out.println("a=" + a + "a++=" + d);
        System.out.println("");
        
        //relational
        System.out.println(a==b);
        System.out.println(a!=b);
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println("");
        
        //logical
        boolean x = true;
        boolean y = false;
        boolean and = x && y;
        boolean or = x || y;
        boolean not = !x;
        System.out.println("and operation:" + and);
        System.out.println("or operation:" + or);
        System.out.println("not operation:" + not);
    
        
        //ternary
        String result = (a > b)? "a is greater than b" : "a is less than b"; 
     
    }
}