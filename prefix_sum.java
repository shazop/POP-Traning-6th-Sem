import java.util.*;
//prefix sum
//prefix[0]=arr[0] -> base case
//prefix[i]=prefix[i-1]+arr[i]

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int pre[] = new int[n];
        pre[0] = arr[0];
        for(int i=1;i<n;i++){
            pre[i] = pre[i-1]+arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.print(pre[i]+" ");
        }
    }
    
}
