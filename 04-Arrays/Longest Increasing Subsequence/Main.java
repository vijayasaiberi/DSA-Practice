import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
            }
            int dp[]=new int[n];
            for(int i=0;i<n;i++)
            {
                int max=0;
                for(int j=0;j<=i-1;j++)
                {
                    if(arr[i]>arr[j])
                    {
                        max=Math.max(max,dp[j]);
                    }
                }
                dp[i]=1+max;
            }
            int min=Integer.MIN_VALUE;
            for(int i=0;i<n;i++)
            {
                min=Math.max(min,dp[i]);
            }
            System.out.println(min);
        }
     }
}