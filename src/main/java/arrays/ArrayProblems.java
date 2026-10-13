package arrays;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;


public class ArrayProblems {
    public static void main(String[] args) {
        int[] arr = {12, 54, 0, 46, 235, 0, 76, 346, 64, 3, 3, 1000};
        int a;
        int b;
        int[] ar = {2, 2, 3, 3, 4, 6, 6};
        int[] prices = {7, 1, 5, 3, 6, 4};
        int[] vote = {2, 2, 1, 1, 1, 2, 2};
        int[] missing = {3, 0, 1};
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int[] duplicate = {1, 2, 3, 1};
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        int[] sum = {2, 7, 11, 15};
        int target = 7;
        int[] remove = {3, 2, 2, 3};
        int val = 3;
        int[] singleNums = {4, 1, 2, 1, 2, 4, 5};
        int[] digits = {1, 9, 9}; // 123-> 124 199-> 200 999->1000
        int[] sumarr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        String str = "A man, a plan, a canal: Panama";
        String s = "leetcode";
        int[] numsarr = {2, 7, 11, 15};
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int[] numss = {1, 3, 5, 7, 9, 11, 13};
        int[] numsss = {1, 3, 5, 6};
        String input = "Hello World Java";
        //String str = "214369811";
        int[] dupes = {1, 2, 3, 2, 4, 1, 5};


        //System.out.println(twoSumSorted(numsarr,target));

//        System.out.println(Arrays.toString(nums));
        //System.out.println(containsDuplicate(duplicate));
        // System.out.println(Arrays.toString(twoSum(sum, target)));
//        int[] nums1 = {1, 2, 3, 0, 0, 0};
//        int[] nums2 = {2, 5, 6};
        // System.out.println(removeDuplicates(ar));
//
        //   System.out.println(Arrays.toString(twoSumSorted(numsarr,target)));
        int[] evenOdd = {2, 1, 4, 3, 6, 9, 8, 11};
        findDuplicatesArray(dupes);

    }

    public static int findLargestInt(int[] arr) {
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;

    }

    public static int findSecondLargest(int[] arr) {
        int max1 = arr[0];
        int max2 = arr[1];

        if (arr[0] > arr[1]) {
            max1 = arr[0];
            max2 = arr[1];
        } else if (arr[1] > arr[0]) {
            max1 = arr[1];
            max2 = arr[0];
        }

        for (int i = 2; i < arr.length; i++) {
            if (arr[i] > max1) {
                max2 = max1;
                max1 = arr[i];

            } else if (arr[i] > max2) {
                max2 = arr[i];
            }

        }

        return max2;

    }

    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;

            }

        }
        return true;

    }

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    //LeetCode 283
    public static void moveZeroes(int[] arr) {
        int z = 0;
        int nz = 0;
        while (nz < arr.length) {
            if (arr[nz] != 0) {
                int temp = arr[nz];
                arr[nz] = arr[z];
                arr[z] = temp;
                nz++;
                z++;
            } else {
                nz++;
            }
        }

    }

    //LeetCode 26
    public static int removeDuplicates(int[] ar) {
        int rd = 0;
        for (int i = 1; i < ar.length; i++) {
            if (ar[rd] != ar[i]) {
                rd++;
                ar[rd] = ar[i];
            }

        }
        return rd + 1;
    }

    //LeetCode 121
    public static int maxProfit(int[] prices) {
        int lowestPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            int currentPrice = prices[i];

            if (currentPrice < lowestPrice) {
                lowestPrice = currentPrice;
            }

            int todaysProfit = currentPrice - lowestPrice;

            if (todaysProfit > maxProfit) {
                maxProfit = todaysProfit;
            }

        }
        return maxProfit;

    }

    //LeetCode 88
    public static void mergeSortedArray(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                k--;
                i--;

            } else {
                nums1[k] = nums2[j];
                k--;
                j--;
            }
        }


    }

    //LeetCode 169
    public static int majorityElement(int[] vote) {


        int candidate = 0;
        int count = 0;

        for (int i = 0; i < vote.length; i++) {
            if (count == 0) {
                candidate = vote[i];
            }
            if (candidate == vote[i]) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;


    }

    //LeetCode 268
    public static int missingNumber(int[] missing) {
        int sum = 0;
        int n = missing.length;
        for (int i = 0; i < missing.length; i++) {
            sum = sum + missing[i];
        }
        int actualSum = n * (n + 1) / 2;
        int missingNumber = actualSum - sum;

        return missingNumber;

    }

    //LeetCode 189
    public static void reverseMethod(int[] nums, int start, int end) {

        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotateArray(int[] nums, int k) {
        k = k % nums.length;
        reverseMethod(nums, 0, nums.length - 1);
        reverseMethod(nums, 0, k - 1);
        reverseMethod(nums, k, nums.length - 1);


    }

    public static boolean containsDuplicate(int[] duplicate) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < duplicate.length; i++) {
            if (set.contains(duplicate[i])) {
                return true;
            }
            set.add(duplicate[i]);
        }
        return false;

    }

    //   public static int[] intersectionOfTwoArrays(int[] nums1, int[] nums2) {
//        HashSet<Integer> set1 = new HashSet<>();
//        HashSet<Integer> result = new HashSet<>();
//
//        for (int i = 0; i < nums1.length; i++) {
//            set1.add(nums1[i]);
//        }
//
//        for (int i = 0; i < nums2.length; i++) {
//            if (set1.contains(nums2[i])) {
//                result.add(nums2[i]);
//            }
//        }
//   }

    public static int[] twoSum(int[] sum, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < sum.length; i++) {
            int current = sum[i];
            int needed = target - current;
            if (map.containsKey(needed)) {
                return new int[]{map.get(needed), i};
            } else {
                map.put(current, i);
            }
        }
        return new int[]{};
    }

    //Leetcode 27
    public static int removeElement(int[] remove, int val) {
        int count = 0;
        for (int i = 0; i < remove.length; i++) {
            if (remove[i] != val) {
                remove[count] = remove[i];
                count++;
            }
        }
        return count;

    }

    public static int singleNumber(int[] singleNums) {
        int value = 0;
        for (int i = 0; i < singleNums.length; i++) {
            value = value ^ singleNums[i];
        }
        return value;
    }

    //LeetCode 66
    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] == 9) {
                digits[i] = 0;
            } else {
                digits[i]++;
                return digits;
            }
        }
        digits = new int[digits.length + 1];
        digits[0] = 1;
        return digits;
    }

    public static int maximumSubarray(int[] sumarr) {
        int sum = 0;
        int maxSum = sumarr[0];

        for (int i = 0; i < sumarr.length; i++) {
            sum = sum + sumarr[i];
            if (sum > maxSum) {
                maxSum = sum;
            }
            if (sum < 0) {
                sum = 0;
            }

        }
        return maxSum;

    }

    //LeetCode 125
    public static boolean isValidPalindrome(String str) {
        str = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;


    }

    public static int firstUniqueChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    //Leetcode 167
    public static int[] twoSumSorted(int[] numsarr, int target) {
        int left = 0;
        int right = numsarr.length - 1;

        while (left < right) {
            if (numsarr[left] + numsarr[right] < target) {
                left++;
            } else if (numsarr[left] + numsarr[right] > target) {
                right--;
            } else {
                return new int[]{left + 1, right + 1};
            }
        }
        return null;
    }

    //Leetcode 11
    public static int containerWithMostWater(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            int area = width * minHeight;

            if (area > maxArea) {
                maxArea = area;
            }
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;


    }

    //LeetCode 704
    public static int binarySearch(int[] numss, int target) {
        int left = 0;
        int right = numss.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (numss[mid] == target) {
                return mid;
            }
            if (numss[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    //LeetCode 35
    public static int searchInsert(int[] numsss, int target) {
        int left = 0;
        int right = numsss.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (numsss[mid] == target) {
                return mid;
            }
            if (numsss[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode reverseLinkedList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    public static ListNode middleOfLinkedList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;

    }

    public static ListNode mergeTwoLists(ListNode a, ListNode b) {
        if (a == null) return b;
        if (b == null) return a;
        if (a.val < b.val) {
            a.next = mergeTwoLists(a.next, b);
            return a;
        } else {
            b.next = mergeTwoLists(a, b.next);
            return b;
        }

    }

    public static boolean isAnagram(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.charAt(i);
            if (!map.containsKey(ch)) {
                return false;
            }

            map.put(ch, map.get(ch) - 1);

            if (map.get(ch) < 0) {
                return false;
            }
        }
        return true;


    }

    public static void evenOdd(int[] arr) {
        //char ch[] = str.toCharArray();
        String even = "";
        String odd = "";

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even = even + arr[i] + " ";
            } else {
                odd = odd + arr[i] + " ";
            }
        }
        System.out.println(even);
        System.out.println(odd);
    }

    public static void swapWithoutThirdVar() {
        int a = 10;
        int b = 20;

        System.out.println("Before Swapping a and b: " + a + " " + b);


//                              a = a ^ b;
//                              b = a ^ b;
//                              a = a ^ b;
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("Before Swapping a and b: " + a + " " + b);

    }

    public static void reverseWords(String input) {
        String[] words = input.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];


            for (int j = word.length() - 1; j >= 0; j--) {
                result = result + word.charAt(j);

            }
            result = result + " ";

        }

        System.out.println(result);


    }

    public static void findDuplicatesArray(int[] dupes) {
        for (int i = 0; i < dupes.length; i++) {
            for (int j = i + 1; j < dupes.length; j++) {
                if (dupes[i] == dupes[j]) {
                    System.out.println(dupes[i]);
                    break;
                }
            }
        }
    }


}
