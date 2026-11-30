import java.io.*;
import java.util.*;
public class Median{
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
            }
            PriorityQueue<Integer> minheap=new PriorityQueue<>();
            PriorityQueue<Integer> maxheap=new PriorityQueue<>(Collections.reverseOrder());
            for(int i=0;i<n;i++)
            {
    
                if(maxheap.size()==0 ||arr[i]<maxheap.peek())
                {
                    maxheap.add(arr[i]);
                }
                else
                {
                    minheap.add(arr[i]);
                }
                int size=maxheap.size()-minheap.size();
                if(size<0)
                {
                    maxheap.add(minheap.poll());
                }
                else if(size>1){
                    minheap.add(maxheap.poll());
                }
            
            System.out.print(maxheap.peek()+" ");
            }
            System.out.println();
        }
   }
}