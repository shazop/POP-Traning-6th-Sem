import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n;
      int val;
      n = sc.nextInt();
      int arr[] = new int[n];
      for(int i=0;i<n;i++){
        val = sc.nextInt();
        arr[i] = val;
      }
      int t = sc.nextInt();
      int l=0;
      int r=n-1;
      int min = Integer.MAX_VALUE;
      int i=0,j=0;
      while(l<r){
        int sum = arr[l] + arr[r];
        int diff = Math.abs(t-sum);
        if(diff<min){
          min = diff;
          i = arr[l];
          j = arr[r];
        }
        if(sum<t){
          l++;
        }
        else{
          r--;
        }
      }
      System.out.println(i+" "+j);
      System.out.println("Diff: "+min);
    }
}
