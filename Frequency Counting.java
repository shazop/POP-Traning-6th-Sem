import java.util.*;

//Frequency Counting

public class Main {
    public static void main(String[] args) {
        int arr[] = {10,20,30,50,30,10,20};
        HashMap <Integer,Integer> map = new HashMap<>();
        for(int n:arr){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        System.out.print(map);
    }
}
