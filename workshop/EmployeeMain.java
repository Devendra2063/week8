package workshop;
public class EmployeeMain
{
    public static void main(String[] args)
    {
        Employee E1= new Employee(30000);
        double grossSalary=E1.calculateGrossSalary();
        double basicSalary=E1.getbasicSalary();
        System.out.println("Basic Salary = "+ basicSalary);
        System.out.println("Gross Salary = "+ grossSalary); 

    }
}