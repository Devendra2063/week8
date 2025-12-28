package workshop;

public class Student
{
    private String name;
    private int id;
    private String address;
    private long contact;
    private static String  CollegeName="Islington College";
    //constructors
    public Student(int id, String name, String address,long contact)
    {
        this.name=name;
        this.id=id;
        this.address=address;
        this.contact=contact;
    }
    // seters and gaters methods
    
    public void setName(String name)
    {
        this.name=name;
        
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setId(int id)
    {
        this.id=id;
    }
    
    public int getId()
    {
        return this.id;
    }
    
     public void setAddress(String address)
    {
        this.address=address;
        
    }
    
    public String getAddress()
    {
        return this.address;
    }
    
    public void setcontact(long contact)
    {
        this.contact=contact;
        
    }
    
    public long getcontact()
    {
        return this.contact;
    }
    
    void DisplayInfo()
    {
        System.out.println("ID of the student "+this.id);
        System.out.println("Name of the student "+this.name);
        System.out.println("Address of the student "+this.address);
        System.out.println("Contact number of the student "+this.contact);
    }
    
    public static void Display()
    {
        System.out.println("College name of the student "+ CollegeName);
    }
}