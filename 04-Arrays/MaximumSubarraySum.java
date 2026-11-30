import java.io.*;
import java.util.*;
public class MaximumSubarraySum{
    void subarraysum(int ar[],int n)
    {
        int ans=Integer.MIN_VALUE;
       int s=0;
       int e=0;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            for(int j=i;j<n;j++)
            {
                     sum+=ar[j];
                     if(sum>ans)
                     {
                        ans=sum;
                        s=i;
                        e=j;
                     }
            }
        }
       System.out.println(ans+" "+s+" "+e);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0)
        {
            int n=sc.nextInt();
            int ar[]=new int[n];
            for(int i=0;i<n;i++)
            {
                ar[i]=sc.nextInt();
            }
            Main m= new Main();
            m.subarraysum(ar,n);
        }
   }
}