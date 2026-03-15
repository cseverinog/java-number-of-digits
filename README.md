# java-number-of-digits

**Explanation of `numberOfDigits`**

1. The function takes a `long` number and returns the number of digits as an `int`.

2. First case: the number 0 has exactly one digit.

3. Use absolute value to convert negatives to positive so the minus sign isn’t counted.

4. Start an initial counter, this will track how many digits we find.

5. Loop through digits, each division by 10 removes the last digit. Each loop iteration counts one digit.

6. Return result, the total number of iterations equals the number of digits.
