import java.io.*;
import java.util.*;
public class Equal0sand1s{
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
                if(arr[i]==0)
                {
                    arr[i]=-1;
                }
            }
             int maxlen=0;
            HashMap<Integer,Integer> map=new HashMap<>();
            map.put(0,-1);
            int prefix[]=new int[n];
            prefix[0]=arr[0];
            for(int i=1;i<n;i++)
            {
                prefix[i]=prefix[i-1]+arr[i];
            }
            for(int i=0;i<n;i++)
            {
                if(map.containsKey(prefix[i]))
                {
                    int prev=map.get(prefix[i]);
                    maxlen=Math.max(maxlen,i-prev);
                }
                else{
                    map.put(prefix[i],i);
                }
            }
            System.out.println(maxlen);
            
        }
   }
}