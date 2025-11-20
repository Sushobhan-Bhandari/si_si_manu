
/**
 * Operators and Variables
 *
 * @author Sushov
 * @version v1.0
 */
public class _Hello
{   
    public static void main(String[] args){
    int age = 20;
    double weight = 70.5;
    String name = "Sushov";
    
    System.out.println("My name is " + name + " And, my age is " + age);
    
    int a = 10;
    int b = 15;
    int c = 3;
    
    int add = a + b;
    int sub = b - a;
    int multi = a * b;
    int div = b/c;
    int rem = a%c;
    
    System.out.println("addition: " + add + " substraction: " + sub + " multiplication: " + multi + " division: " + div + " remainder: " + rem);
    System.out.println(a==b); //False
    System.out.println(a!=b); //True
    
    System.out.println(a>b); //False
    System.out.println(a<b); //True
    
    System.out.println(a>=b); // False
    System.out.println(a<=b); //True
    
    int h=1;
    
    System.out.println(h); //h=1
    System.out.println(++h); //h=2, ++h=2
    
    System.out.println(h); // h=2
    System.out.println(h++); // h=3, h++ = 2
    System.out.println(h); // h=3
}
}