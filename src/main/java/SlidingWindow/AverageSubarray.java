//package SlidingWindow;
//
//public class AverageSubarray {
//    public static void main(String[] args) {
//        int[] arr = {1, 3, 2, 6, -1, 4, 1, 8, 2};
//        int k = 5;
//        System.out.println(findAverages(arr,k));
//
//    }
//
//    public static double[] findAverages(int[] arr, int k) {
//        int sum = 0;
//        double[] average = {};
//        for (int i = 0; i < k; i++) {
//            sum = sum + arr[i];
//        }
//        average = sum / k;
//
//        for (int i = k; i < arr.length; i++) {
//            sum = sum - arr[i - k] + arr[i];
//            average = sum / k;
//        }
//
//        return average;
//    }
//}
