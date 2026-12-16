import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int arr[] = new int[n];
      for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
      }
      int k = sc.nextInt();
      int sum=0;
      int maxsum=0;
      for(int i=0;i<k;i++){
        sum += arr[i];
      }
      maxsum = sum;
      for(int i=k;i<n;i++){
        sum = sum-arr[i-k] + arr[i];
        maxsum = Math.max(maxsum,sum);
      }
      System.out.print(maxsum);
    }
}
