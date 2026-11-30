import java.io.*;
import java.util.*;
public class ProductofXORofPairs{
    static long mod=1000000007;
static long productofxor(int arr[],int n)
{
    long ans=1;
    if(n>3000)return 0;
    else
    {
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                ans=(ans*(arr[i]^arr[j]))%mod;
            }
        }
    }
    return ans;
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0)
        {
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
            }
            long a=productofxor(arr,n);
            System.out.println(a);
        }
        }
}