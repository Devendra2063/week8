package tutorial;

public class main
{
    public static void main(String[] args)
    {
        calculator calc=new calculator();
        //instance, void, non paratermised
        calc.displayInfo();
        calc.add(10,20); //actual parameters
        
        int fixNum=calc.getFixedNumber();
        
        System.out.println("The fixed numnber is:" +fixNum);
        int mul=calc.muntiply(10,20);
        System.out.println("The muntiply is:" +mul);
        String fixNUM=calc.getFixedNUMBER();
        
        System.out.println("The fixed Word is:" +fixNUM);
        
        
        // invocation of static method ---------> use class name 
        int sq=calc.square(9);
        System.out.println("The square is:" +sq);
        
        //student objects
        
        student st1= new student("Ram",101);
        
    }
    
}