# Contributing to Java Programs Repository

Thank you for contributing!

## Adding a New Program

1. Place new classes in one of the existing 15 package directories under `programs/` (`mathbasics`, `strings`, `arrays`, `algorithms`, `oopds`, `recursion`, `dp`, `bitmanipulation`, `treesgraphs`, `linkedlists`, `intervals`, `heapsgreedy`, `matrices`, `designpatterns`, or `collectionsutils`) using JDK 17+ compatible Java.
2. Expose reusable public methods with input validation alongside a runnable `main(String[] args)` method.
3. Add test cases verifying normal behavior and edge/error cases in `test/ProgramSuiteTest.java`, `test/Batch1Test.java`, or `test/Batch2Test.java` using `TestAssert`.
4. Update the **Program Catalog** table in `README.md`.

## Verification

Compile all packages and run the full assertion suite before opening a PR:
```bash
mkdir -p out
find programs test -name "*.java" > sources.txt
javac --release 17 -Xlint:all -d out @sources.txt
java -ea -cp out ProgramSuiteTest
```
