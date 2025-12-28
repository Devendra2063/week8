package workshop;

public class Employee
{
    private double basicSalary;
    
    public void setbasicSalary(double basicSalary)
    {
        this.basicSalary=basicSalary;
    
    }
    
    public double getbasicSalary()
    {
        return this.basicSalary;
    }
    
    public Employee(double basicSalary)
    {
        this.basicSalary=basicSalary;
    }
    
    public double calculateGrossSalary()
    {
        double grossSalary=0;
        grossSalary=basicSalary*0.2+basicSalary;
        return grossSalary;
    }
    
    
}