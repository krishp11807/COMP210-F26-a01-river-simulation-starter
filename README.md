# Assignment 1: River Simulation, in Java this time

**COMP210, Fall 2026**

| |                                                                                                |
|---|------------------------------------------------------------------------------------------------|
| Released | Thursday, August 20                                                                            |
| Due | Friday, August 28, 5:00pm                                                                      |
| Points | 50                                                                                             |
| AI rung | No AI for this one.  Try doing it independently, so you know where your knowledge is starting. |
| Collaboration | Talk through the ideas with anybody. Type your own code and your own worksheet.                |

## Why this exists

If you took COMP110 you have already built this program once, in Python: a
river, some fish, some bears, and a week during which the bears eat, everybody
gets older, a few animals die, and the rest reproduce. The rules have not
changed. The language has.

That is the whole point. You know exactly what the program is supposed to do,
so every bit of your attention can go to how Java says it: declared types,
constructors instead of `__init__`, `this` instead of `self`, `ArrayList`
instead of a list, and braces instead of indentation. By the end you should be
able to look at a small Python class and write the Java version without
looking anything up.

If you came from AP CSA instead and never saw the Python, nothing is lost. The
walkthrough spells out every rule, and the Python is only ever shown next to
the Java as a comparison.

## Parts

### Part 1: Worksheet (15 points)

`worksheet.md`. About fifteen minutes, no IDE needed, and it is meant to be
done **before** you write the code. Three questions: translate a few lines of
Python to Java, trace one day of the river by hand, and explain two things
Java makes you think about that Python let you ignore.

Answer in the file itself, or in your own document with the same numbering.
Submit as `.md`.

### Part 2: The code (30 points)

A Maven project, already in this folder, with `Fish` finished and everything
else stubbed out with `TODO`s. You open it in IntelliJ and fill in the `TODO`s
in `Bear.java`, `River.java`, and `RiverSimulation.java`, in the order the
walkthrough gives them.

`walkthrough.md` is the step-by-step spec. It also has a short "Java you will
need" section at the top and the exact output your finished program should
print.

You check your work by running `RiverSimulation` and comparing what it prints
to the expected output in the walkthrough. The Gradescope autograder checks
each method on its own, so a program whose output matches but whose methods
cut corners (say, a `viewRiver` that prints hard-coded numbers) will not score
well. Write each method to do what its comment says.

### Part 3: Reflection (5 points)

A separate **Reflection** assignment on Gradescope, which you fill out online
once the code is finished. Three short prompts, two or three sentences each.
There is nothing to upload and nothing to append to your worksheet.

## What to turn in

1. **Worksheet answers**, `.md` on Gradescope.
2. **Your code**: submit the entire `assignment-01` folder, from the root, to
   the Gradescope autograder. That is the folder with `pom.xml` in it, and it
   includes `src/`, so do not upload the `.java` files by themselves. Submit as
   many times as you like; the best score counts.
   - **Your chatlog**, if you used AI, per the syllabus. Because you submit the
     whole folder, a `log.md` in the root comes along with it.
3. **Reflection**: fill out the separate Reflection assignment on Gradescope.

Leave out `target/`, which is just Maven's build output.

## Grading

| Part | Points |
|---|---|
| Q1: Python to Java translation | 5 |
| Q2: Trace one day by hand | 6 |
| Q3: Two things Java makes you say | 4 |
| Autograder, Part I (Bear, River setup, one week) | 10 |
| Autograder, Part II (ages, hunger, eating, reproduction) | 16 |
| Autograder, full-week output for 10 fish and 2 bears | 4 |
| Reflection | 5 |

Late work follows the syllabus policy.

## Using AI 

If you used AI, attach your transcript as a file called `log.md` in the root of
the `assignment-01` folder and say which LLM you were interacting with. It gets
submitted along with everything else when you upload the folder.

## Files

```
assignment-01/           <- open THIS folder in IntelliJ
  README.md              this file
  worksheet.md           Part 1, three questions, do it first
  walkthrough.md         Part 2, the step-by-step spec
  pom.xml                Maven build; lets IntelliJ see this as a project
  .gitignore             keeps target/ and IDE files out of git
  src/main/java/comp210/a1/
    Fish.java            finished, read it as the model
    Bear.java            TODOs
    River.java           TODOs
    RiverSimulation.java TODOs (three lines)
```

`pom.xml` and `src/` have to stay at the top level of this folder. Move them into
a subfolder and IntelliJ stops seeing a Maven project, which means no sources
root and no green run arrow.
