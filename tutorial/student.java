package tutorial;

public class student
{
    String name;
    int id;
    
    //,Access Modifer><classname>(){}
    
    // constructor overloading 
    public student(String name)
    {
        this.name=name;
    }
    public student(int id )
    {
        this.id=id;
    }
    public student(String nme,int id )
    {
        this.name=nme;
        this.id=id;
    }
}