import java.io.*;
import java.util.*;
public class NonDecreasingSubarrays{
public static long sub(long a[],int n)
{
    long c=1;
    long t=1;
    for(int i=1;i<n;i++)
    {
        if(a[i]>=a[i-1])
        {
            c++;
        }
        else
        {
            c=1;
        }
        t+=c;
    }
return t;
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            long a[]=new long[n];
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextLong();
            }
            System.out.println(sub(a,n));
        }
     }
}