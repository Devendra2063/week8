package workshop;

public class StudentTest
{
    public static void main (String [] args)
    {
        
    Student st1= new Student(101,"Hari","Kamalpokhari",9767279110l);
    st1.DisplayInfo();
    st1.Display();
    
    st1.setId(102);
    st1.setName("Devendra");
    st1.setAddress("Raniban");
    st1.setcontact(9701365936l);
    st1.DisplayInfo();
    st1.Display();
    }   
}