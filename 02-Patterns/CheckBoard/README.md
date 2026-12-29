CheckBoard

Generate and print an enlarged checkered pattern of size 2N x 2N made of '*' and '-' blocks based on matrix indices for multiple test cases.

Input Format

The first line of input contains an integer T representing the number of test cases. It is followed by T lines, each containing a single integer N representing the pattern scaling factor.

Output Format

For each test case, print "Case #[test_case_number]:" followed by a 2N x 2N grid showing the checkered layout where adjacent 2x2 blocks alternate between '*' and '-'.

Constraints
```
1 <= T <= 50
1 <= N <= 20
```
Example

Input
```
2
1
2
```
Output
```
Case #1:

**--
**--
--**
--**

Case #2:

****----
****----
****----
****----
----****
----****
----****
----****
```