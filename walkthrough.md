# A1 Walkthrough: The River, in Java

Goal: a `River` full of `Fish` and `Bear` objects that survives a week. At the
end, it will print the expected output for eight days as shown at the bottom of
Part II.

Budget two to three hours across a few sittings. Part I is mostly typing. Part
II is where the thinking is.

---

## Step 0: Open the project and run it once

1. **File > Open**, pick the `assignment-01` folder (the one with `pom.xml` in
   it), and trust the project. IntelliJ reads `pom.xml` and imports it as a
   Maven project. You will know it worked when `src/main/java` turns blue in
   the Project tool window and the four `.java` files show no red.
2. Check the JDK under **File > Project Structure > Project**. Anything 17 or
   newer is fine. If the box is empty, open the dropdown, pick **Download
   JDK**, and take 21 from any vendor.
3. Open `src/main/java/comp210/a1/RiverSimulation.java`. Click the green arrow
   in the gutter next to `main` and choose **Run 'RiverSimulation.main()'**. A
   Run window opens at the bottom and prints nothing, because `main` is empty.
   That is the right result for now. Each step below tells you what the Run
   window should show once the step is done.

If `mvn` in a terminal says "command not found", that is expected. IntelliJ
carries its own Maven and you do not need one.

---

## Java you will need

Everything below is in the L2 slides and the Python to Java cheatsheet on
Gradescope. This is the subset that matters for the river.

### A class, side by side

```python
# Python                              // Java
class Fish:                           public class Fish {
    def __init__(self):                   private int age;
        self.age = 0
                                          public Fish() {
    def one_day(self):                        this.age = 0;
        self.age += 1                     }

                                          public int getAge() {
                                              return this.age;
                                          }

                                          public void oneDay() {
                                              this.age += 1;
                                          }
                                      }
```

Things to notice, because each one will come up:

- Fields are declared once, at the top, with a type. Python invents
  `self.age` the first time you assign it; Java wants to know about `age`
  before any method runs.
- The constructor has the class's name and no return type. That is the
  `__init__`.
- `this` is `self`, except you do not list it as a parameter. Java passes it
  for you.
- Fields are `private`, so code outside the class reads them through a getter
  like `getAge()`. That is why `River` says `f.getAge()` and never `f.age`.
- A method that returns nothing says `void`. A method that returns an `int`
  says `int`, and the compiler will refuse to build if some path forgets to
  return one.
- Names: `one_day` becomes `oneDay`, `hunger_score` becomes `hungerScore`.
  Classes are `CapitalizedLikeThis`, everything else is `camelCase`.

### Lists

`ArrayList<Fish>` is Java's list-of-Fish. The `<Fish>` is the part Python never
asked you for: this list holds fish and only fish, and the compiler will hold
you to it.

| Python | Java |
|---|---|
| `self.fish = []` | `this.fish = new ArrayList<>();` |
| `self.fish.append(Fish())` | `this.fish.add(new Fish());` |
| `len(self.fish)` | `this.fish.size()` |
| `self.fish[0]` | `this.fish.get(0)` |
| `self.fish.pop(0)` | `this.fish.remove(0)` |
| `for f in self.fish:` | `for (Fish f : this.fish) {` |

`remove(0)` removes whatever is at index 0 and slides everything else down,
same as Python's `pop(0)`. You need `import java.util.ArrayList;` at the top of
any file that uses one; `River.java` already has it.

### Integer division

Python's `n // 2` is Java's `n / 2`, as long as both sides are `int`. `7 / 2`
is `3`. There is no separate operator; `/` on two ints already drops the
fractional part. (This is the one that catches people who try `n / 2.0`, which
gives you a `double` and will not compile where an `int` is expected.)

The two are not quite the same operator, though: on negatives Java rounds
toward zero and Python rounds down, so Java's `-7 / 2` is `-3` where Python's
`-7 // 2` is `-4`. No count in the river ever goes negative, so it will not
bite you here.



### Do not remove from a list while looping over it

In Python, mutating a list inside `for x in the_list` silently skips elements.
Java is louder about it: it throws `ConcurrentModificationException` and stops
your program. The fix is the same one the COMP110 version asked for. Make a new
list, add the survivors to it, then point the field at the new list.

```java
ArrayList<Fish> survivors = new ArrayList<>();
for (Fish f : this.fish) {
    if (/* f should stay */) {
        survivors.add(f);
    }
}
this.fish = survivors;
```

---

## Part I

### 1. Bear (`Bear.java`)

Open `Bear.java`. The two fields, `age` and `hungerScore`, are already
declared, and so are the two getters. Your job is the method bodies.

**1.1** In the constructor, set `this.age` and `this.hungerScore` to `0`.

**1.2** In `oneDay()`, add 1 to `age`. Leave `hungerScore` alone for now; Part
II changes that.

### 2. Fish (`Fish.java`)

Already done. Read it. `Bear` should look like it with one more field.

### 3. River (`River.java`) and the simulation (`RiverSimulation.java`)

`River` has three fields: `day`, `bears`, and `fish`. The constructor is
written for you. Read it before moving on, because you are going to reuse its
loop-and-add pattern twice in Part II.

**3.1** In `RiverSimulation.main`, make a `River` named `myRiver` with 10 fish
and 2 bears. The constructor's parameters are `(numFish, numBears)`, in that
order.

**3.2** Fill in `viewRiver()` so it prints exactly:

```
~~~ Day 0: ~~~
Fish population: 10
Bear population: 2
```

where `0`, `10`, and `2` are the current day and the two list sizes. Three
calls to `System.out.println` with string concatenation is the expected
approach. The autograder compares the output character for character, so
watch the spaces and the colons.

**3.3** Back in `main`, call `myRiver.viewRiver()`. Run `main`. You should see
the three lines above.

### 4. One day, one week

**4.1** `oneRiverDay()` in `River` is already written. Look at it. It bumps the
day, ages every animal, and then calls five more methods, all of which are
still empty. It ends by calling `viewRiver()`.

**4.2** Fill in `oneRiverWeek()`: call `oneRiverDay()` seven times.

**4.3** In `main`, after `viewRiver()`, call `myRiver.oneRiverWeek()` and run
it. You should see day 0 followed by days 1 through 7, with the populations
stuck at 10 and 2 on every line, since nobody eats, dies, or reproduces yet.
Eight blocks of three lines. That is the end of Part I.

---

## Part II

### 1. Removing animals

**1.1 `checkAges()`.** A fish with `age > 3` leaves the river. A bear with
`age > 5` leaves the river. Use the new-list approach from the "Java you will
need" section, once for `fish` and once for `bears`. (Real fish and bears live
longer than this. We just do not want the simulation to run all semester.)

**1.2 `removeFish(int amount)`.** Remove `amount` fish from the **front** of the
list, meaning index 0, `amount` times. Taking 3 fish off the front of a 6-fish
list leaves the old 4th fish sitting at index 0. The autograder checks exactly
that, not just the count.

Checkpoint: run `main`. Days 1 through 3 still read 10 and 2. On day 4 every
fish turns 4 and the fish population drops to 0. On day 6 every bear turns 6
and the bears go too. Days 6 and 7 read 0 and 0.

### 2. Hunger

**2.1** Back in `Bear.oneDay()`, also subtract 1 from `hungerScore`. A bear that
does nothing all day gets hungrier.

**2.2** Fill in `Bear.eat(int numFish)`: add `numFish` to `hungerScore`.

**2.3** `River.bearsEating()`. Loop over the bears. For each one, if the river
has at least 5 fish **at that moment**, the bear eats 3: call `removeFish(3)`
and then `bear.eat(3)`. The "at that moment" matters. With 7 fish and 3 bears,
the first bear eats and the second one finds 4 fish and goes hungry.

**2.4** `River.checkHunger()`. Any bear with `hungerScore < 0` leaves the
river. New-list approach again.

Checkpoint: run `main`. Day 1 should read 4 fish and 2 bears (each bear ate
3). Days 2 and 3 are the same, since 4 fish is too few for anyone to eat. On
day 4 both bears' hunger scores hit -1 and they are removed, and the fish turn
4 and are removed in the same day, so day 4 through day 7 read 0 and 0.

### 3. Reproduction

**3.1** `repopulateBears()`. Each pair of bears produces one cub, so with `n`
bears add `n / 2` new `Bear` objects. Three bears make one cub, not one and a
half.

**3.2** `repopulateFish()`. Each pair of fish produces four offspring, so with
`n` fish add `(n / 2) * 4` new `Fish` objects. Do the division first. With 3
fish, `(3 / 2) * 4` is `4`, but `3 * 4 / 2` is `6`, and the autograder knows
the difference.

### Expected output

Run `main` one more time. With 10 fish and 2 bears the finished program prints
exactly this:

```
~~~ Day 0: ~~~
Fish population: 10
Bear population: 2
~~~ Day 1: ~~~
Fish population: 12
Bear population: 3
~~~ Day 2: ~~~
Fish population: 7
Bear population: 4
~~~ Day 3: ~~~
Fish population: 12
Bear population: 4
~~~ Day 4: ~~~
Fish population: 7
Bear population: 4
~~~ Day 5: ~~~
Fish population: 12
Bear population: 4
~~~ Day 6: ~~~
Fish population: 7
Bear population: 1
~~~ Day 7: ~~~
Fish population: 12
Bear population: 0
```

The bears are gone by the end of the week and the fish are fine. If yours
matches line for line, you are done with the code. If a day is off, the first
day whose numbers are wrong tells you which method to look at.

---

## Reflection

Once your output matches, fill out the **Reflection** assignment on Gradescope.
Three short prompts, two or three sentences each, answered online.

---
