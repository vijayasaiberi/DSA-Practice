import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int total=0;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
            total+=arr[i];
        }
         if(total%3!=0)
            {
                System.out.println("false");
                return;
            }
        int sum=0,parts=0;
        int target=total/3;
        for(int i=0;i<n;i++)
        {
            sum+=arr[i];
            if(sum==target)
            {
                parts++;
                sum=0;
            }

        }
        if(parts>=3)
        {
            System.out.println("true");
        }
        else
        {
           System.out.println("false"); 
        }  
     }
}