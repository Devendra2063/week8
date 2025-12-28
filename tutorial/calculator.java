package tutorial;

public class calculator
{
    //INstance Method 
    
    //void return type + no parameterrs
    public void displayInfo()
    {
        System.out.println("Welcome to Calculator APP.");
    }
    
    // void return type + parameters
    
    //method overloading 
    
    public void add(int a, int b)
    {
        System.out.println("Sum of two numbers is:"+(a+b));
    }
    
    public void add(double a, double b )
    {
        System.out.println("Sum of two numbers is:"+(a+b));
    }
    
     public void add(int a, int b, int c )
    {
        System.out.println("Sum of three numbers is:"+(a+b+c));
    }
    
    public void add(double a, int b, int c )
    {
        System.out.println("Sum of three numbers is:"+(a+b+c));
    }
    //return type + NO parameters
    public int getFixedNumber()
    {
        return 10;
    }
    
    public String getFixedNUMBER()
    {
        return "Hello";
    }
    
    public int muntiply(int a, int b )//mormal parameters
    {
        return a*b;
    }
    
    //stastic method + retun type + parameters
    public static int square(int x)
    {
        return x*x;
    }
}