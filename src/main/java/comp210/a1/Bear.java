package comp210.a1;

/**
 * One bear living by the river.
 *
 * A bear has an age, like a fish, plus a hunger score. The hunger score drops
 * by one every day and goes back up when the bear eats. If it ever goes
 * negative the river removes the bear (see River.checkHunger).
 *
 * Fish.java is finished and has the same shape as this file. When you are not
 * sure what the Java for something looks like, go look at how Fish did it.
 */
public class Bear {

    /** How many days this bear has been alive. Starts at 0. */
    private int age;

    /**
     * How well fed this bear is. Starts at 0, drops by 1 each day, rises by the
     * number of fish eaten. Below 0 means the bear has starved.
     */
    private int hungerScore;

    /**
     * A brand new bear: age 0, hunger score 0.
     *
     * Part I, step 1.1. Set both fields. (Java happens to start int fields at 0
     * on its own, but say it anyway; a constructor that states its starting
     * values is one you can read without knowing that rule.)
     */
    public Bear() {
        // TODO Part I, step 1.1
    }

    /** @return this bear's age in days */
    public int getAge() {
        return this.age;
    }

    /** @return this bear's hunger score */
    public int getHungerScore() {
        return this.hungerScore;
    }

    /**
     * One day passes: the bear gets one day older (Part I, step 1.2) and, once
     * you reach Part II, one point hungrier.
     */
    public void oneDay() {
        // TODO Part I, step 1.2: age goes up by 1
        // TODO Part II, step 2.1: hungerScore goes down by 1
    }

    /**
     * The bear eats some fish, which raises its hunger score by that many.
     *
     * @param numFish how many fish were eaten
     */
    public void eat(int numFish) {
        // TODO Part II, step 2.2
    }
}
