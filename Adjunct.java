/**
 * Represents an adjunct employee paid by hours worked and hourly rate.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/06/2026
 */
public class Adjunct extends Employee {

    private double hours;
    private double hrRate;

    /**
     * Default constructor that initializes hours and hourly rate to 0.0.
     */
    public Adjunct() 
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    /**
     * Constructor with parameters that initializes name, hire year, ID number, hours, and hourly rate.
     *
     * @param name     The employee's name.
     * @param hireYear The year hired.
     * @param idNum    The employee's ID number.
     * @param hours    The number of hours worked.
     * @param hrRate   The hourly pay rate.
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) 
    {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Sets the hours worked for the adjunct employee.
     *
     * @param hours The number of hours.
     */
    public void setHours(double hours) 
    {
        this.hours = hours;
    }

    /**
     * Gets the hours worked for the adjunct employee.
     *
     * @return The number of hours.
     */
    public double getHours() 
    {
        return hours;
    }

    /**
     * Sets the hourly rate for the adjunct employee.
     *
     * @param hrRate The hourly pay rate.
     */
    public void setHrRate(double hrRate) 
    {
        this.hrRate = hrRate;
    }

    /**
     * Gets the hourly rate for the adjunct employee.
     *
     * @return The hourly pay rate.
     */
    public double getHrRate() 
    {
        return hrRate;
    }

    /**
     * Calculates and returns salary as hours multiplied by hourly rate.
     *
     * @return The calculated salary.
     */
    public double getSalary() 
    {
        return hours * hrRate;
    }

    /**
     * Returns employee details along with hours, hourly rate, and calculated salary.
     *
     * @return Formatted string representation of the adjunct employee.
     */
    @Override
    public String toString() 
    {
        return super.toString()
                + String.format("\nHours: %.1f, Hourly Rate: %.2f, Salary: $%,.2f",
                        hours, hrRate, getSalary());
    }
}