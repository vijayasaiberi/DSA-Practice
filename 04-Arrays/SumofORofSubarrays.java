import java.io.*;
import java.util.*;
public class SumofORofSubarrays{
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
       long ans=0;
       for(int b=0;b<31;b++)
       {
        long c=0,sub=0;
        for(int i=0;i<n;i++)
       {
        c++;
        if(((arr[i]>>b)&1)==1)
        {
            sub+=c*(n-i);
            c=0;
        }
       }
       ans+=(1<<b)*sub;
       }
       System.out.println(ans);
        }
  }
}
