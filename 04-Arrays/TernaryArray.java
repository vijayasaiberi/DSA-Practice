import java.io.*;
import java.util.*;
public class TernaryArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        int[] arr=new int[N];
        for(int i=0;i<N;i++)
        {
            arr[i]=sc.nextInt();
        }
        int total=0;
         for(int i=0;i<N;i++)
         {
            int x=arr[i];
            int min=Integer.MAX_VALUE;
            for(int j=0;j<=2;j++)
            {
                if(j!=x)
                {
                    min=Math.min(min,Math.abs(arr[i]-j));
                }
            }
            total+=min;
         }
         System.out.println(total);
     }
}