import java.util.Scanner;
import java.util.Arrays;

public class MaxElement{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read the number of elements
        int n = sc.nextInt();
        
        // Initialize the array
        int[] arr = new int[n];
        
        // Read space-separated elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        // Find and print the maximum value using Streams (closest to Python's max())
        int max = Arrays.stream(arr).max().getAsInt();
        System.out.println(max);
        
        sc.close();
    }
}
