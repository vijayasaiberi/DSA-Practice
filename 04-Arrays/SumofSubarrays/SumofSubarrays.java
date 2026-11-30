package SumofSubarrays;
import java.io.*;
import java.util.*;
public class SumofSubarrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       int arr[]=new int[n];
       for(int i=0;i<n;i++)
       {
        arr[i]=sc.nextInt();
       }
       long prefix[]=new long[n];
       prefix[0]=arr[0];
       for(int i=1;i<n;i++)
       {
        prefix[i]=prefix[i-1]+arr[i];
       }
        int q=sc.nextInt();
        while(q-->0)
        {
            int i=sc.nextInt();
            int j=sc.nextInt();
           long res=0;
           if(i==0)
           {
            res=prefix[j];
           }
           else
           {
            res=prefix[j]-prefix[i-1];
           }
        System.out.println(res);
        }
   }
}