// 1. print all the element that occurs execetly once .

// public class selfTry {
//     public static void main(String[] args){
//         int[] arr = {10,20,10 , 30 , 300};

//         for ( int i=0; i<arr.length ; i++){
//             if(){

//             }
//         }
//     }
// }

// answer of question 1 by taking help of AI
// public class NoHashNested {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 2, 4, 1, 5};
//         int n = arr.length;

//         for (int i = 0; i < n; i++) {
//             int count = 0;
//             for (int j = 0; j < n; j++) {
//                 if (arr[i] == arr[j]) {
//                     count++;
//                 }
//             }
//             if (count == 1) {
//                 System.out.print(arr[i] + " ");
//             }
//         }
//     }
// }

// 2 . print each element with it's frequency 
// import java.util.Arrays;

// public class FrequencyWithoutVisited {
//     public static void printFrequencies(int[] arr) {
//         if (arr.length == 0) return;

//         // Sort the array so duplicates are adjacent
//         Arrays.sort(arr); 
//         // Example: {1, 2, 3, 2, 4, 1, 5, 1} ;
//         // Becomes: {1, 1, 1, 2, 2, 3, 4, 5}

//         int count = 1;
//         for (int i = 0; i < arr.length; i++) {
//             // If we are at the last element OR the next element is different
//             if (i == arr.length - 1 || arr[i] != arr[i + 1]) {
//                 System.out.println("Element: " + arr[i] + " | Frequency: " + count);
//                 count = 1; // Reset count for the next new number
//             } else {
//                 count++; // Same number continues, increment count
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 2, 4, 1, 5, 1};
//         printFrequencies(arr);
//     }
// }

// 3 . printing those element that are coming even times in the array 

// import java.util.HashSet;

// public class selfTry {
//     public static void main(String[] args) {
//         HashSet<Integer> set = new HashSet<>() ;
//         int[] arr = { 1, 1, 2, 4, 2, 8,3,3, 2, 5, 2, 5, 8 };

//         for (int i : arr) {
//             int count = 0;
//             for (int j : arr) {
//                 if (i == j) {
//                     count++;
//                 }
//             }
//             if (count % 2 == 0) {
//                 set.add(i);
//             }
//         }
//         System.out.println(set);
//     }
// }


// 4 . printing those element that are coming odd times in the array 

import java.util.HashSet;

public class selfTry{
    public static void main(String[] args){
        int[] arr = { 1 ,3,8,3,5,1,3,6,2,1,8,1};
        HashSet<Integer> set = new HashSet<>();

        for ( int i:arr){
            if(set.contains(i))set.remove(i);
            else{
                set.add(i);
            }
        }
        System.out.println(set);
    }
}