/**
 * Represents an employee extending Person with a hire year and an ID number.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/06/2026
 */
public class Employee extends Person {

    private int hireYear;
    private String idNum;

    /**
     * Default constructor that calls super and sets hireYear to 0 and idNum to "Onboarding".
     */
    public Employee() 
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Constructor with parameters that sets name, hire year, and ID number.
     *
     * @param name     The employee's name.
     * @param hireYear The year the employee was hired.
     * @param idNum    The employee's unique ID number.
     */
    public Employee(String name, int hireYear, String idNum) 
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Sets the hire year of the employee.
     *
     * @param hireYear The year hired.
     */
    public void setHireYear(int hireYear) 
    {
        this.hireYear = hireYear;
    }

    /**
     * Gets the hire year of the employee.
     *
     * @return The year hired.
     */
    public int getHireYear() 
    {
        return hireYear;
    }

    /**
     * Sets the ID number of the employee.
     *
     * @param idNum The new ID number.
     */
    public void setIdNum(String idNum) 
    {
        this.idNum = idNum;
    }

    /**
     * Gets the ID number of the employee.
     *
     * @return The employee's ID number.
     */
    public String getIdNum() 
    {
        return idNum;
    }

    /**
     * Calculates years of service by subtracting hireYear from CURRENT_YEAR.
     *
     * @return The number of years of service.
     */
    public int getServiceYears() 
    {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Compares two Employee objects for equality based on their ID number.
     *
     * @param obj The object to compare against.
     * @return True if both objects are Employees with matching ID numbers ignoring case.
     */
    @Override
    public boolean equals(Object obj) 
    {
        boolean isEqual = false;
        if (obj != null && getClass() == obj.getClass()) {
            Employee copy = (Employee) obj;
            if (idNum != null && idNum.equalsIgnoreCase(copy.idNum)) {
                isEqual = true;
            }
        }
        return isEqual;
    }

    /**
     * Returns a formatted string with employee name, ID number, hire year, and years of service.
     *
     * @return Formatted string representation of the employee.
     */
    @Override
    public String toString() 
    {
        return super.toString()
                + "\nID Number: " + idNum
                + "\nYear Hired: " + hireYear + ", Years Of Service: " + getServiceYears();
    }
}