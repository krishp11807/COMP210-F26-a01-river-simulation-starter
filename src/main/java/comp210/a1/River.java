package comp210.a1;

import java.util.ArrayList;

/**
 * A river with a population of fish and a population of bears.
 *
 * Every day, in this order: the day counter goes up, every animal ages, the
 * bears eat, starving bears are removed, old animals are removed, the fish
 * reproduce, the bears reproduce, and the river prints its status. That whole
 * sequence is oneRiverDay(), which is already written. Your job is the methods
 * it calls.
 */
public class River {

    /** Which day of the simulation we are on. Day 0 is before anything happens. */
    private int day;

    /** Every bear currently living by the river. */
    private ArrayList<Bear> bears;

    /** Every fish currently living in the river. */
    private ArrayList<Fish> fish;

    /**
     * A new river on day 0 with the given number of fish and bears.
     *
     * This is the Java version of River.__init__ from COMP110, and it is written
     * for you. Notice the pattern: make an empty ArrayList, then loop and add a
     * new object each time. You will write that same pattern twice more in the
     * repopulate methods.
     *
     * @param numFish  how many fish to start with
     * @param numBears how many bears to start with
     */
    public River(int numFish, int numBears) {
        this.day = 0;

        this.fish = new ArrayList<>();
        for (int i = 0; i < numFish; i++) {
            this.fish.add(new Fish());
        }

        this.bears = new ArrayList<>();
        for (int i = 0; i < numBears; i++) {
            this.bears.add(new Bear());
        }
    }

    /** @return the current day */
    public int getDay() {
        return this.day;
    }

    /** @return the list of bears currently in the river */
    public ArrayList<Bear> getBears() {
        return this.bears;
    }

    /** @return the list of fish currently in the river */
    public ArrayList<Fish> getFish() {
        return this.fish;
    }

    /**
     * Prints the current day and the two population counts, exactly like this
     * (three lines, no extras):
     *
     * <pre>
     * ~~~ Day 0: ~~~
     * Fish population: 10
     * Bear population: 2
     * </pre>
     *
     * Part I, step 3.2. The number of fish is the size of the list, not a
     * separate counter.
     */
    public void viewRiver() {
        System.out.println("~~~ Day " + this.day + ": ~~~");
        System.out.println("Fish population: " + this.fish.size());
        System.out.println("Bear population: " + this.bears.size());
    }

    /**
     * Simulates one full day in the river. Already written; do not change the
     * order of these calls; the expected output depends on it.
     */
    public void oneRiverDay() {
        this.day += 1;

        for (Bear bear : this.bears) {
            bear.oneDay();
        }
        for (Fish f : this.fish) {
            f.oneDay();
        }

        this.bearsEating();
        this.checkHunger();
        this.checkAges();
        this.repopulateFish();
        this.repopulateBears();

        this.viewRiver();
    }

    /**
     * Simulates seven days in a row.
     *
     * Part I, step 4.2. Call oneRiverDay() seven times.
     */
    public void oneRiverWeek() {
        for (int i = 0; i < 7; i++) {
            this.oneRiverDay();
        }
    }

    /**
     * Removes every fish older than 3 days and every bear older than 5 days.
     *
     * Part II, step 1.1. Do not remove from a list while you are looping over
     * it; Java will throw a ConcurrentModificationException at you. Build a new
     * list of the survivors, then point the field at the new list.
     */
    public void checkAges() {
        ArrayList<Fish> newFish = new ArrayList<>();
        for (Fish f : this.fish) {
            if (f.getAge() <= 3) {
                newFish.add(f);
            }
        }
        this.fish = newFish;

        ArrayList<Bear> newBears = new ArrayList<>();
        for (Bear bear : this.bears) {
            if (bear.getAge() <= 5) {
                newBears.add(bear);
            }
        }
        this.bears = newBears;
    }

    /**
     * Removes the given number of fish from the front of the list (index 0
     * first). You may assume there are at least that many fish.
     *
     * Part II, step 1.2.
     *
     * @param amount how many fish to remove
     */
    public void removeFish(int amount) {
        for (int i = 0; i < amount; i++) {
            this.fish.remove(0);
        }
    }

    /**
     * Every bear gets a turn. If there are at least 5 fish in the river when a
     * bear's turn comes, that bear eats 3 of them: remove 3 fish from the river
     * and tell the bear it ate 3.
     *
     * Part II, step 2.3.
     */
    public void bearsEating() {
        for (Bear bear : this.bears) {
            if (this.fish.size() >= 5) {
                this.removeFish(3);
                bear.eat(3);
            }
        }
    }

    /**
     * Removes every bear whose hunger score is below 0. Same new-list approach
     * as checkAges.
     *
     * Part II, step 2.4.
     */
    public void checkHunger() {
        ArrayList<Bear> newBears = new ArrayList<>();
        for (Bear bear : this.bears) {
            if (bear.getHungerScore() >= 0) {
                newBears.add(bear);
            }
        }
        this.bears = newBears;
    }

    /**
     * Each pair of bears produces one cub: with n bears, n / 2 new bears are
     * added. (Integer division, so 3 bears make 1 cub.)
     *
     * Part II, step 3.1.
     */
    public void repopulateBears() {
        int numNewBears = this.bears.size() / 2;
        for (int i = 0; i < numNewBears; i++) {
            this.bears.add(new Bear());
        }
    }

    /**
     * Each pair of fish produces four offspring: with n fish, (n / 2) * 4 new
     * fish are added.
     *
     * Part II, step 3.2.
     */
    public void repopulateFish() {
        int numNewFish = (this.fish.size() / 2) * 4;
        for (int i = 0; i < numNewFish; i++) {
            this.fish.add(new Fish());
        }
    }
}
