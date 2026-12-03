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
import java.util.Arrays;

public class FrequencyWithoutVisited {
    public static void printFrequencies(int[] arr) {
        if (arr.length == 0) return;

        // Sort the array so duplicates are adjacent
        Arrays.sort(arr); 
        // Example: {1, 2, 3, 2, 4, 1, 5, 1} ;
        // Becomes: {1, 1, 1, 2, 2, 3, 4, 5}

        int count = 1;
        for (int i = 0; i < arr.length; i++) {
            // If we are at the last element OR the next element is different
            if (i == arr.length - 1 || arr[i] != arr[i + 1]) {
                System.out.println("Element: " + arr[i] + " | Frequency: " + count);
                count = 1; // Reset count for the next new number
            } else {
                count++; // Same number continues, increment count
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5, 1};
        printFrequencies(arr);
    }
}