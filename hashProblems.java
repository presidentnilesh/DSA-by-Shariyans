// 1. print all the element that occurs execetly once (use hash/hashmap)

import java.util.HashSet;

public class hashProblems {
    public static void main(String[] args){
       int[] arr = { 1, 2,3 ,1, 1, 3,1,1,1,1 ,6, 7};
       HashSet<Integer> set = new HashSet<>();

       for ( int x : arr){
        set.add(x);
       }

       System.out.println(set);
    }
}
