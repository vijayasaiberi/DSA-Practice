Hollow Diamond

Generate and print a hollow diamond-shaped star pattern of dimensions N x N based on mathematical coordinate distances for multiple test cases.

Input Format

The first line of input contains an integer T representing the number of test cases. It is followed by T lines, each containing a single odd integer N representing the width and height of the diamond grid.

Output Format

For each test case, print "Case #[test_case_number]:" followed by an N x N grid showing a hollow diamond outline drawn with '*' and padded with spaces.

Constraints

1 <= T <= 50<br>
3 <= N <= 99 (N is always an odd integer)

Example

Input
```
2
5
7
```
Output
```
Case #1:

  *  
 * * 
*   *
 * * 
  *  
Case #2:

   *   
  * *  
 *   * 
*     *
 *   * 
  * *  
   *   
```