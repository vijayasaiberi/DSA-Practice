import java.io.*;
import java.util.*;
public class LongestContiguous1s{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int c=0,ans=0;
        for(int j=0;j<n;j++)
        {
            if(a[j]==1)
            {
                c++;
                ans=Math.max(ans,c);
            }
            else
            {
                c=0;
            }
        
        }
        System.out.println(ans);
    }
}