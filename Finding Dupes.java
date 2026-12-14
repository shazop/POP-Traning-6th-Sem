import java.util.*;

//Finding Dupes

public class Main {
    public static void main(String[] args) {
        int arr[] = {1,2,3,5,3,6,72,3,2,1};
        HashSet <Integer> set = new HashSet<>();

        for(int n:arr){
            if (set.contains(n)){
                System.out.print("Dupe");
                return;
            }
            set.add(n);
        }
        System.out.print("No");
    }
}
