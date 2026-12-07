/**
 * Driver application demonstrating Person, Employee, FullTime, and Adjunct classes.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/06/2026
 */
public class HRDemo {

    /**
     * Runs the HR demonstration scenarios and prints staff records.
     */
    public static void main(String[] args) 
    {
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);

        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);

        Person[] staff = {fred, barney, wilma, betty, wilma2};
        printStaff(staff);

        boolean samePerson = wilma.equals(wilma2);
        System.out.println("\nwilma and wilma2 are the same person: " + samePerson + "\n");

        if (samePerson) {
            wilma.setName("Slate, Wilma");
        }

        Person[] staff2 = {fred, barney, wilma, betty};
        printStaff(staff2);
    }

    /**
     * Prints each Person in the provided array with a sequential Employee label.
     *
     * @param staffArray Array of Person objects to display.
     */
    private static void printStaff(Person[] staffArray) 
    {
        int index = 0;
        for (Person person : staffArray) {
            System.out.println("Employee" + (index + 1));
            System.out.println(person);
            System.out.println();
            index++;
        }
    }
}