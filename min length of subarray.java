import java.util.*;

//Min length of subarray whose sum greater or equal to the target
public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int arr[] = new int[n];
      for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
      }
      int target = sc.nextInt();
      int left=0;
      int sum=0;
      int min=Integer.MAX_VALUE;
      
      for(int right=0;right<n;right++){
        sum +=arr[right];
        while(sum>=target){
          min = Math.min(min,right-left+1);
          sum -=arr[left];
          left++;
        }
      }
      if(min==Integer.MAX_VALUE){
        System.out.print("0");
      }
       else {
            System.out.print(min); 
        }
    }
}
