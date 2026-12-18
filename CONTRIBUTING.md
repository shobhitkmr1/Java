# Contributing to Java Programs Repository

Thank you for contributing!

## Adding a New Program

1. Place new classes in the matching package directory (`programs/mathbasics`, `programs/strings`, `programs/arrays`, `programs/algorithms`, or `programs/oopds`) using JDK 17+ compatible Java.
2. Expose reusable public methods with input validation alongside a runnable `main(String[] args)` method.
3. Add test cases verifying normal behavior and edge/error cases in `test/ProgramSuiteTest.java`.
4. Update the **Program Catalog** table in `README.md`.

## Verification

Compile all packages and run the full assertion suite before opening a PR:
```bash
mkdir -p out
find even-or-odd programs test -name "*.java" > sources.txt
javac --release 17 -d out @sources.txt
java -ea -cp out ProgramSuiteTest
```
