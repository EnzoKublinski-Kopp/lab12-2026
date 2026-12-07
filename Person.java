/**
 * Represents a person with a name and a shared current year constant.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/06/2026
 */
public class Person {

    private String name;
    public static final int CURRENT_YEAR = 2026;

    /**
     * Default constructor that initializes name to "No name yet".
     */
    public Person() 
    {
        name = "No name yet";
    }

    /**
     * constructor with parameters that initializes the person's name.
     *
     * @param name The name of the person.
     */
    public Person(String name) 
    {
        this.name = name;
    }

    /**
     * Sets the name of the person.
     *
     * @param name The new name to assign.
     */
    public void setName(String name) 
    {
        this.name = name;
    }

    /**
     * Gets the name of the person.
     *
     * @return The person's name.
     */
    public String getName() 
    {
        return name;
    }

    /**
     * Returns a formatted string with the person's name.
     *
     * @return Formatted string containing the name.
     */
    @Override
    public String toString() 
    {
        return "Name: " + name;
    }
}