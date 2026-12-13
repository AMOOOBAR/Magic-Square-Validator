Magic Square Validator (Java)

Project Description

The Magic Square Validator is a Java program that checks whether a given square matrix is a valid normal magic square.

A normal magic square contains numbers from 1 to n², where each number appears exactly once, and the sums of all rows, columns, and both diagonals are equal.

Concepts Used

- 2-D Arrays
- Nested Loops
- Boolean Methods
- Aggregation (Sum Calculation)
- Conditional Statements
- Java Scanner Class

Algorithm

1. Read the order of the matrix.
2. Accept matrix elements using a 2-D array.
3. Check whether all numbers are within the range 1 to n².
4. Check whether all numbers are unique.
5. Calculate the sum of the first row.
6. Verify that all row sums are equal.
7. Verify that all column sums are equal.
8. Calculate both diagonal sums.
9. Compare the diagonal sums with the magic sum.
10. Return "true" if all conditions are satisfied; otherwise, return "false".

Sample Input

Enter order of matrix: 3
Enter matrix elements:
8 1 6
3 5 7
4 9 2

Sample Output

Entered Matrix:
8   1   6
3   5   7
4   9   2

It is a Magic Square

How to Run

1. Install Java JDK.
2. Open the project in VS Code.
3. Open the terminal.
4. Compile the program:

javac MagicSquareValidator.java

5. Run the program:

java MagicSquareValidator

Time and Space Complexity

- Time Complexity: O(n²)
- Space Complexity: O(n²) including the matrix and uniqueness-checking array.

Author

AMOOOBAAR

Language

Java
