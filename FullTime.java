/**
 * Represents a full-time employee with an annual salary.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/06/2026
 */
public class FullTime extends Employee {

    private double salary;

    /**
     * Default constructor that initializes a default FullTime employee with salary 0.0.
     */
    public FullTime() 
    {
        super();
        salary = 0.0;
    }

    /**
     * Constructor with parameters that initializes name, hire year, ID number, and salary.
     *
     * @param name     The employee's name.
     * @param hireYear The year hired.
     * @param idNum    The employee's ID number.
     * @param salary   The annual salary.
     */
    public FullTime(String name, int hireYear, String idNum, double salary) 
    {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * Sets the annual salary of the full-time employee.
     *
     * @param salary The new salary amount.
     */
    public void setSalary(double salary) 
    {
        this.salary = salary;
    }

    /**
     * Returns the salary of the full-time employee.
     *
     * @return The salary amount.
     */
    public double getSalary() 
    {
        return salary;
    }

    /**
     * Returns employee details along with formatted salary.
     *
     * @return Formatted string representation of the full-time employee.
     */
    @Override
    public String toString() 
    {
        return super.toString() + String.format("\nSalary: $%,.2f", getSalary());
    }
}