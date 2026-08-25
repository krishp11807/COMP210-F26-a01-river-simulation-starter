package comp210.a1;

/**
 * One fish in the river.
 *
 * This class is finished. It is the smallest class in the assignment, so read
 * it carefully: Bear follows the same shape with one more field and one more
 * method. If you did the COMP110 version, this is fish.py with types and braces.
 *
 * <pre>
 *   class Fish:                          public class Fish {
 *       def __init__(self):                  private int age;
 *           self.age = 0                     public Fish() { this.age = 0; }
 *       def one_day(self):                   public void oneDay() { this.age += 1; }
 *           self.age += 1                }
 * </pre>
 */
public class Fish {

    /** How many days this fish has been alive. Starts at 0. */
    private int age;

    /** A brand new fish, age 0. */
    public Fish() {
        this.age = 0;
    }

    /** @return this fish's age in days */
    public int getAge() {
        return this.age;
    }

    /** One day passes: the fish gets one day older. */
    public void oneDay() {
        this.age += 1;
    }
}
