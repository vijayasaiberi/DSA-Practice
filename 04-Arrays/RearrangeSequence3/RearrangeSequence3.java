import java.io.*;
import java.util.*;
public class RearrangeSequence3{
    int rearrange(int a[],int n)
    {
        int ans=0;
        for(int i=0;i<n;i++)
        {
            HashSet<Integer> hs=new HashSet<>();
            int max=Integer.MIN_VALUE,min=Integer.MAX_VALUE;
            for(int j=i;j<n;j++)
            {
                hs.add(a[j]);
                if(a[j]>max)
                {
                    max=a[j];
                }
                if(a[j]<min)
                {
                    min=a[j];
                }
                if(max-min+1==hs.size())
                {
                    ans=Math.max(ans,j-i+1);
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        for(int t=0;t<T;t++)
        {
            int n=sc.nextInt();
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
            }
            Main m=new Main();
            System.out.println(m.rearrange(a,n));
        }
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
    }
}