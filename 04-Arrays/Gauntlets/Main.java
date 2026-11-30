import java.io.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       
        HashSet<Integer> hs=new HashSet<>();
        int pairs=0;
        for(int i=0;i<n;i++)
        {
            int color=sc.nextInt();
            if(hs.contains(color))
            {
                pairs++;
                hs.remove(color);
            }
            else
            {
                hs.add(color);
            }
        }
        System.out.println(pairs);
     }
}