import java.util.Scanner;
public class NumberDistribution{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Read the number of elements
        int n = sc.nextInt();
        // Initialize the array
        int[] arr = new int[n];
        int zeroCount = 0;
        int posCount = 0;
        int negCount = 0; // matching your 'neg_s' logic
        // Read elements and count them in a single loop
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();  
            if (arr[i] == 0) {
                zeroCount++;
            } else if (arr[i] > 0) {
                posCount++;
            } else {
                negCount++;
            }
        }
        // Print the counts separated by a space
        System.out.println(zeroCount + " " + posCount + " " + negCount);
    }
}
