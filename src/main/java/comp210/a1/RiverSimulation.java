package comp210.a1;

/**
 * Runs the river simulation: 10 fish, 2 bears, one week.
 *
 * Click the green arrow next to main() to run it and watch the populations go
 * by. The expected output for 10 fish and 2 bears is in walkthrough.md.
 */
public class RiverSimulation {

    public static void main(String[] args) {
        River myRiver = new River(10, 2);

        myRiver.viewRiver();

        myRiver.oneRiverWeek();
    }
}
