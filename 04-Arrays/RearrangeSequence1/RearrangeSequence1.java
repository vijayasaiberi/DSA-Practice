import java.io.*;
import java.util.*;
public class RearrangeSequence1{
     int rearrange(int ar[],int n)
     {
        int ans=0;
        for(int i=0;i<n;i++)
        {
            int max=Integer.MIN_VALUE,min=Integer.MAX_VALUE;
            for(int j=i;j<n;j++)
            {
                if(ar[j]>max)
                {
                max=ar[j];
                }
                if(ar[j]<min)
                {
                min=ar[j];
                }
                if(max-min+1 == j-i+1)
                {
                    ans=Math.max(ans,j-i+1);
                }
            }
        }
        return ans;
     }
    public static void main(String[] args) {
        Main m=new Main();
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
            System.out.println(m.rearrange(ar,n));
        }   
    }
}