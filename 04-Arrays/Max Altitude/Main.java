import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        int ans=0;
        int sum=0;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            sum=sum+a[i];
        if(sum>ans)
        {
        ans=sum; 
        }
        }
        System.out.println(ans);
        }
   }