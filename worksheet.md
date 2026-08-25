# A1 Worksheet: Reading the River in Java

**Name:** Krish
**Onyen:** krishp21

Three questions, 15 points, about fifteen minutes. Do this before you do the
walkthrough; it is designed to make the code go faster. Write your answers
directly under each prompt.

---

## Question 1: Python to Java (5 points)

Here is a Python class that did not make it into the river.

```python
class Otter:
    def __init__(self):
        self.fish_eaten = 0

    def eat(self, count):
        self.fish_eaten += count

    def is_full(self):
        return self.fish_eaten >= 4
```

**1a.** Write the Java version. Call it `Otter`, keep the field private, and
give it a constructor (the `__init__`) and a getter for the field. `eat` takes
an `int count`; `is_full` becomes `isFull()` and returns a `boolean`.

```java
public class Otter {
    private int fishEaten;
    
    public otter() {
        this.fishEaten = 0;
    }
    public void eat (int count){
        this.fishEaten += count;
    }
    public boolean isFull() {
        return this.FishEaten >= 4;
    } 
}
```

**1b.** Fill in the Java column. Some of this may require you to look at the [ArrayList API](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/ArrayList.html).  Assume `fish` is an `ArrayList` of Fish objects, and
`n` is an `int`.

| Python | Java                |
|---|---------------------|
| `len(self.fish)` | `fish.size()`         |
| `n // 2` | `n/2`                 |
| `for f in self.fish:` | `for (Fish f : fish)` |

---

## Question 2: One day, by hand (6 points)

Read through the code to understand how it is all put together. Every rule you
need for this question is in the comments above the methods in `River.java` and
`Bear.java`, even though the method bodies themselves are still empty.

A river starts with **7 fish and 3 bears** (not the 10 and 2 from the
walkthrough). Trace `oneRiverDay()` once. The method runs its steps in this
order:

1. `day` goes up by 1
2. every bear's `oneDay()`, then every fish's `oneDay()`
3. `bearsEating()`
4. `checkHunger()`
5. `checkAges()`
6. `repopulateFish()`
7. `repopulateBears()`
8. `viewRiver()`

Fill in the state **At the end of each step**. For hunger, list one number per bear, in
list order; write `gone` for a bear that has been removed.

| After step         | Fish count | Bear count | Bear hunger scores |
|--------------------|------------|------------|--------------------|
| start (day 0)      | 7          | 3          | 0, 0, 0            |
| 2: everyone ages   | 7          | 3          | -1, -1, -1         |
| 3: bearsEating     | 4          | 3          | 2, -1, -1          |
| 4: checkHunger     | 4          | 1          | 2, gone, gone      |
| 5: checkAges       | 4          | 1          | 2                  |
| 6: repopulateFish  | 12         | 1          | 2                  |
| 7: repopulateBears | 12         | 1          | 2                  |

**2a.** What does `viewRiver()` print at the end of this day? Write all three
lines exactly.

```
~~~ Day 1: ~~~
Fish population: 12
Bear population: 1
```

**2b.** Not all of the three bears got to eat. What is the smallest number of
starting fish that would let all three bears eat on day 1? Defend your answer.

```
11 Fish
```

---

## Question 3: Things Java makes you say out loud (4 points)

**3a.** The river's fish live in an `ArrayList<Fish>` (meaning an ArrayList that holds only Fish objects). In Python the list was
just `self.fish = []`. Suppose, somewhere in `River`, you wrote
`this.fish.add(new Bear());`. What happens, and when? Contrast that with
`self.fish.append(Bear())` in the Python version.

```
It will not compile. Java checks the type when you write the code before the program runs because it only accepts Fish objects.
In Python, self.fish.append(Bear()) would usually work because Python lists can hold varied types. Python would not stop you immediately.
```

**3b.** `age` in `Fish` is `private`, yet `River.checkAges()` has to know every
fish's age to decide who stays. How does `River` get at it, and what is the
`private` stopping someone from doing? One or two sentences.

```
River can still find out a fish’s age by using something like getAge(). 
Private means other classes can’t directly access the age field, so they can’t do fish.age or change it themselves.

```

---

## Submitting

Turn this in with your answers, as a .md on Gradescope.  The code goes to Gradescope separately; see `README.md`.
