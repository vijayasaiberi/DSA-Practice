import java.io.*;
import java.util.*;

public class SumofArrayElements{

    public static void main(String[] args) {
        int t;
    Scanner sc=new Scanner(System.in);
    t=sc.nextInt();
    for(int i=0;i<t;i++)
    {
        long sum=0;
        int n=sc.nextInt();
        long arr[]=new long[n];
        for(int k=0;k<n;k++)
        {
        arr[k]=sc.nextLong();
        }
        for(int j=0;j<n;j++)
        {
        sum=sum+arr[j];
        }
        System.out.println(sum);
    }
    }
}