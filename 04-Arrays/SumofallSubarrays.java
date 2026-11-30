import java.io.*;
import java.util.*;
public class SumofallSubarrays{
    long subarray(int a[],int n)
    {
        long t=0;
        long s=0;
        for(int i=0;i<n;i++)
        {
          s=(n-i)*(i+1);
        
        t+=s*a[i];
        }
        return t;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0)
        {
            int n=sc.nextInt();
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
            }
            Main m=new Main();
            System.out.println(m.subarray(a,n));

        }
   }
}