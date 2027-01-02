import java.util.*;
public class LeetCode {

    //Two Sum -- brute forc=
    public int[] twoSum(int[] nums, int target) {
       for(int i = 0;i<nums.length;i++){
        for(int j = i + 1;j<nums.length;j++){
            if((nums[i]+nums[j]) == target){
                return new int[]{i,j};
            }
        }
       }
        return new int[]{-1,-1}; 
    }

    //Two Sum -- using HashMap
    public int[] twoSumUsingHashMap(int[] nums, int target) {   
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int complement = target - nums[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};      
    }  
    //Longest Common Prefix
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length-1];
        StringBuilder sb = new StringBuilder("");
        int minLength = Math.min(first.length(),last.length());
        for(int i = 0;i<minLength;i++){
            if(first.charAt(i) == last.charAt(i)){
                sb.append(first.charAt(i));
            }
            else{
                break;
            }
        }
        return sb.toString();
    }

    // Maximum Subarray
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for(int i = 0;i<nums.length;i++){
            currSum += nums[i];
            maxSum = Math.max(currSum,maxSum);
            if(currSum < 0){
                currSum = 0;
            }
        }
        return maxSum;
    }

    //Trapped Rainwater 
    public int trap(int[] height) {
        if (height.length == 0) return 0;
         //Left Max Array
         int n = height.length;
         int[] leftMax = new int[n];
         leftMax[0] = height[0];
         for(int i = 1;i<n;i++){
            leftMax[i] = Math.max(leftMax[i-1],height[i]);
         }

         //Right Max Array
         int[] rightMax = new int[n];
         rightMax[n - 1] = height[n - 1];
         for(int i = n-2;i>=0;i--){
            rightMax[i] = Math.max(rightMax[i+1],height[i]);
         }

         //logic
         int maxTrappedWater = 0;
         for(int i = 1;i<n;i++){
            int barHeight = height[i];
            int minBeside = Math.min(leftMax[i],rightMax[i]);
            maxTrappedWater += (minBeside-barHeight);
         }
        return maxTrappedWater;
    }

    //Trapped Rainwater using Two pointer approach
    public int trap2(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int trappedWater = 0;
        while(left < right){
            if(height[left] < height[right]){
                if(height[left] >= leftMax){
                    leftMax = height[left];
                }
                else{
                    trappedWater += (leftMax - height[left]);
                }
                left++;
            }
            else{
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    trappedWater += rightMax - height[right];
                }

                right--;
            }
        }
        return trappedWater;
    }


    //Rotated sorted array
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left)/2;
            if(nums[mid] == target){
                return mid;
            }
            if(nums[left] <= nums[mid]){
                if(target >= nums[left] && target < nums[mid]){
                    right = mid - 1;
                }
                else{
                    left = mid + 1;
                }
            }
            else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1; // move right
                } else {
                    right = mid - 1; // move left
                }
            }
        }
        return -1;
    }

    //Median of two sorted arrays
    public double findMedianSortedArrays1(int[] nums1, int[] nums2) {
        int mergedArr[] = new int[nums1.length + nums2.length];
        int i = 0,j = 0,k = 0;
        while(k < mergedArr.length && i <nums1.length && j < nums2.length){
            if(nums1[i] < nums2[j]){
                mergedArr[k] = nums1[i];
                i++;
                k++;
            }
            else{
                mergedArr[k] = nums2[j];
                j++;
                k++;
            }
        }

        while(i < nums1.length){
            mergedArr[k] = nums1[i];
            i++;
            k++;
        }

        while(j < nums2.length){
            mergedArr[k] = nums2[j];
            j++;
            k++;
        }
        int m = nums1.length;
        int n = nums2.length;
        if(((m+n)%2) == 0){
            int index1 = ((m+n)/2)-1;
            int index2 = ((m+n)/2);
            double median = (mergedArr[index1]+mergedArr[index2])/2f;
            return median;
        }
        else{
            return mergedArr[(m+n)/2];
        }
    }

    //findMedian Sorted Arrays -- optimized Space Complexity
    public double findMedianSortedArrays2(int[] nums1,int[] nums2){
        int m = nums1.length;
        int n = nums2.length;

        int i = m - 1;
        int j = n - 1;

        int pass = (m + n) / 2;

        int lastBigger = 0;
        int bigger = 0;

        while (pass >= 0) {

            bigger = lastBigger;

            if (i >= 0 && j >= 0) {

                if (nums1[i] > nums2[j]) {
                    lastBigger = nums1[i--];
                } else {
                    lastBigger = nums2[j--];
                }

            } else if (i >= 0) {
                lastBigger = nums1[i--];

            } else if (j >= 0) {
                lastBigger = nums2[j--];
            }

            pass--;
        }

        if ((m + n) % 2 == 0) {
            return ((double) lastBigger + bigger) / 2;
        }

        return lastBigger;
    }

    //Find Median Sorted Arrays -- optimized Time Complexity
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        int half = (m + n + 1) / 2;

        while (low <= high) {

            int i = (low + high) / 2;
            int j = half - i;

            // Boundary values
            int left1 = (i == 0)
                ? Integer.MIN_VALUE : nums1[i - 1];

            int right1 = (i == m)
                ? Integer.MAX_VALUE : nums1[i];

            int left2 = (j == 0)
                ? Integer.MIN_VALUE : nums2[j - 1];

            int right2 = (j == n)
                ? Integer.MAX_VALUE : nums2[j];

            // Correct partition
            if (left1 <= right2 && left2 <= right1) {

                // Odd total elements
                if ((m + n) % 2 != 0) {
                    return Math.max(left1, left2);
                }

                // Even total elements
                return ((long)Math.max(left1, left2)
                      + Math.min(right1, right2)) / 2.0;
            }

            // Move partition left
            else if (left1 > right2) {
                high = i - 1;
            }

            // Move partition right
            else {
                low = i + 1;
            }
        }

        return 0.0;
    }

    //Palindrome Number
    public boolean isPalindrome(int x) {
        if(x < 0){
            return false;
        }
        int reverse = 0;
        int num = x;
        
        while(x > 0){
            int lastdigit = x%10;
            reverse = reverse * 10 + lastdigit;
            x = x/10;
        }
        boolean result = reverse == num?true:false;
        return result;
    }

    //Palindrome Number --more better approach
    public boolean isPalindrome2(int x) {
        if(x < 0 || ((x%10 == 0 && x != 0))){
            return false;
        }
        int reverse = 0;
        while(x > reverse){
            int lastdigit = x%10;
            reverse = reverse * 10 + lastdigit;
            x = x / 10;
        }

        if(x == reverse || x == reverse/10){
            return true;
        }
        else{
            return false;
        }
    }

    //Remove Duplicates from Sorted Array
    public int removeDuplicates(int[] nums) {

        if(nums.length == 0){
            return 0;
        }

        int first = 0;
        int next = 1;

        while(next < nums.length){

            if(nums[first] != nums[next]){
                first++;
                nums[first] = nums[next];
            }

            next++;
        }

        return first + 1;
    }

    //Reverse Integer
    public int reverse(int x) {
        int reverse = 0;

        while (x != 0) {
            int digit = x % 10;

            // Check overflow before multiplication
            if (reverse > Integer.MAX_VALUE / 10 ||
                (reverse == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (reverse < Integer.MIN_VALUE / 10 ||
                (reverse == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reverse = reverse * 10 + digit;
            x /= 10;
        }

        return reverse;
    }

    //spiral matrix
    public List<Integer> spiralOrder(int[][] matrix) {

        int first_row = 0;
        int first_col = 0;

        int end_row = matrix.length - 1;
        int end_col = matrix[0].length - 1;

        List<Integer> result = new ArrayList<>();

        while (first_row <= end_row && first_col <= end_col) {

            // 1. Traverse top row
            for (int i = first_col; i <= end_col; i++) {
                result.add(matrix[first_row][i]);
            }
            first_row++;

            // 2. Traverse right column
            for (int i = first_row; i <= end_row; i++) {
                result.add(matrix[i][end_col]);
            }
            end_col--;

            // 3. Traverse bottom row
            if (first_row <= end_row) {
                for (int i = end_col; i >= first_col; i--) {
                    result.add(matrix[end_row][i]);
                }
                end_row--;
            }

            // 4. Traverse left column
            if (first_col <= end_col) {
                for (int i = end_row; i >= first_row; i--) {
                    result.add(matrix[i][first_col]);
                }
                first_col++;
            }
        }

        return result;
    }

    //Single Number
    public int singleNumber(int[] nums) {
        int result = 0;
        for(int i = 0;i<nums.length;i++){
            result = result ^ nums[i];
        }
        return result;
    }

    //merge two sorted arrays
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j = m+n-1;
        int i = m-1;
        int k = n-1;

        while(i >= 0 && k >= 0){
            if(nums1[i] >= nums2[k]){
                nums1[j] = nums1[i];
                i--;
                j--;
            }
            else if(nums1[i] < nums2[k]){
                nums1[j] = nums2[k];
                k--;
                j--;
            }
        }

        while(i >= 0){
            nums1[j] = nums1[i];
            j--;
            i--;
        }

        while(k >= 0){
            nums1[j] = nums2[k];
            k--;
            j--;
        }
    }

    //Pow(x,n) using binary exponentiation but it didnt worked because of floating point precision issues
    public double myPow(double x, int n) {

        long power = n;
        if(power < 0) {
            x = 1 / x;
            power = -power;
        }

        double ans = 1.0;

        while(power > 0) {
            if((power & 1) == 1) {
                ans *= x;
            }

            x *= x;
            power >>= 1;
        }

        return ans;
    }

    //Pow(x,n) using recursion
    public double myPow3(double x, int n) {

        // long handles Integer.MIN_VALUE safely
        long N = Math.abs((long) n);

        double ans = recursion(x, N);

        // x^-n = 1 / x^n
        return n < 0 ? 1 / ans : ans;
    }

    public double recursion(double x, long n) {

        // Base case
        if (n == 0) {
            return 1;
        }

        // Reduce problem size by half
        double temp = recursion(x, n / 2);

        if (n % 2 == 0) {

            // x^n = x^(n/2) × x^(n/2)
            return temp * temp;

        } else {

            // x^n = x × x^(n/2) × x^(n/2)
            return x * temp * temp;
        }
    }

    //Majority Element -- most optimal
    public int majorityElement(int[] nums) {
        int count = 1;
        int candidate = nums[0];

        for(int i = 1;i<nums.length;i++){
            if(nums[i] == candidate){
                count++;
            }
            else{
                count--;
                if(count == 0){
                    candidate = nums[i];
                    count = 1;
                }
            }
        }
        return candidate;
    }

    //sort colors 
    public void sortColors(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        int mid = 0;

        while(mid <= right){
            if(nums[mid] == 0){
                //swap
                int temp = nums[mid];
                nums[mid] = nums[left];
                nums[left] = temp;
                left++;
                mid++;
            } 
            else if(nums[mid] == 1){
                mid++;
            }
            else{
                //swap
                int temp = nums[mid];
                nums[mid] = nums[right];
                nums[right] = temp;
                right--;
            }
        }
    }

    //4sum
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {

            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            for (int j = i + 1; j < n - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1])
                    continue;

                int left = j + 1;
                int right = n - 1;

                while (left < right) {

                    long sum = (long) nums[i] + nums[j]
                             + nums[left] + nums[right];

                    if (sum == target) {

                        result.add(Arrays.asList(
                            nums[i], nums[j],
                            nums[left], nums[right]
                        ));

                        left++;
                        right--;

                        while (left < right &&
                               nums[left] == nums[left - 1])
                            left++;

                        while (left < right &&
                               nums[right] == nums[right + 1])
                            right--;

                    } 
                    else if (sum < target) {
                        left++;
                    } 
                    else {
                        right--;
                    }
                }
            }
        }

        return result;
    }

    //3Sum
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length - 2; i++){
            if(i > 0 && nums[i] == nums[i-1]){
                continue;
            }
            int target = -nums[i];
            int left = i + 1;
            int right = nums.length - 1;
            while(left < right){
                int sum = nums[left] + nums[right];
                if(sum == target){
                    list.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1]){
                        left++;
                    }
                    while(left < right && nums[right] == nums[right+1]){
                        right--;
                    }
                }
                else if(sum < target){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return list;
    }

    // search a 2D matrix
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0;
        int right = m * n - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            int row = mid/n;
            int col = mid%n;

            if(matrix[row][col] == target){
                return true;
            }
            else if(matrix[row][col] < target){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return false;
    }

    //search in a 2d matrix -II
    public boolean searchMatrix2(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length-1;

        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == target){
                return true;
            }
            else if(matrix[row][col] > target){
                col--;
            }
            else{
                row++;
            }
        }
        return false;
    }

    //set matrix zeroes :-- brute force approach
    public void setZeroes(int[][] matrix) { 
        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j] == 0){
                    for(int k = 0;k<matrix[0].length;k++){
                        if(k != j && matrix[i][k] != 0){
                            matrix[i][k] = -1;
                        }
                    }
                    for(int k = 0;k<matrix.length;k++){
                        if(k != i && matrix[k][j] != 0){
                            matrix[k][j] = -1;
                        }
                    }
                }
            }
        }

        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j] == -1){
                    matrix[i][j] = 0;
                }
            }
        }


    }

    //better approach for set matrix zeroes
    public void setZeroes2(int[][] matrix) {
        int row[] = new int[matrix.length];
        int col[] = new int[matrix[0].length];

        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(matrix[i][j] == 0){
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }   

        for(int i = 0;i<matrix.length;i++){
            for(int j = 0;j<matrix[0].length;j++){
                if(row[i] == 1 || col[j] == 1){
                    matrix[i][j] = 0;
                }
            }
        }
    }

    //Optimized approach for set matrix zeroes
    public void setZeroes(int[][] matrix) {

        boolean firstRow = false;
        boolean firstCol = false;
        int n = matrix[0].length;
        int m = matrix.length;

        for(int j = 0; j < matrix[0].length; j++){
            if(matrix[0][j] == 0){
                firstRow = true;
            }
        }

        for(int i = 0; i < matrix.length; i++){
            if(matrix[i][0] == 0){
                firstCol = true;
            }
        }

        for(int i = 1;i<matrix.length;i++){
            for(int j = 1;j<matrix[0].length;j++){
                if(matrix[i][j] == 0){
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }   

        for(int i = 1;i<matrix.length;i++){
            for(int j = 1;j<matrix[0].length;j++){
                if(matrix[i][0] == 0 || matrix[0][j] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

         if(firstRow){
            for(int j = 0; j < n; j++){
                matrix[0][j] = 0;
            }
        }

        if(firstCol){
            for(int i = 0; i < m; i++){
                matrix[i][0] = 0;
            }
        }
    }

    //Next Permutation
    public void nextPermutation(int[] nums) {

        int i = nums.length - 1;

        // Step 1: Find breaking point
        while(i > 0 && nums[i-1] >= nums[i]){
            i--;
        }

        // Step 2: If no breaking point, reverse entire array
        if(i == 0){
            reverse(nums, 0, nums.length - 1);
            return;
        }

        // Step 3: Find closest greater element
        int j = nums.length - 1;

        while(j >= i && nums[j] <= nums[i-1]){
            j--;
        }

        // Step 4: Swap
        int temp = nums[i-1];
        nums[i-1] = nums[j];
        nums[j] = temp;

        // Step 5: Reverse suffix
        reverse(nums, i, nums.length - 1);
    }

    public void reverse(int[] nums, int left, int right){
        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }

    //Product of Array Except Self
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        int largest = 1;
        boolean arrContainsZero = false;
        for(int i = 0;i<nums.length;i++){
            if(nums[i] != 0){
                largest = largest * nums[i];
            }
            else{
                arrContainsZero = true;
            }
        }

        if(arrContainsZero){
            for(int i = 0;i<nums.length;i++){
                if(nums[i] != 0){
                    answer[i] = 0;
                }
                else{
                    answer[i] = largest;
                }
            }
        }
        else{
            for(int i = 0;i<nums.length;i++){
                answer[i] = largest/nums[i];
            }
        }
        return answer;
    }

    //more optimized approach for product of array except self
    public int[] productExceptSelf2(int[] nums) {
        int answer[] = new int[nums.length];
        for(int i = 0;i<answer.length;i++){
            answer[i] = 1;
        }
        int curr = 1;
        for(int i = 0;i<nums.length;i++){
            answer[i] *= curr;
            curr *= nums[i];
        }

        curr = 1;
        for(int i = nums.length - 1;i>=0;i--){
            answer[i] *= curr;
            curr *= nums[i];
        }

        return answer;
    }

    //merge overlapping intervals
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));

        List<int[]> list = new ArrayList<>();

        int[] prev = intervals[0];
        for(int i = 1;i<intervals.length;i++){
            int[] interval = intervals[i];
            if(interval[0] <= prev[1]){
                prev[1] = Math.max(prev[1],interval[1]);
            }
            else{
                list.add(prev);
                prev = interval;
            }
        }
        list.add(prev);
        return list.toArray(new int[list.size()][]);
    }

    //Longest Substring Without Repeating Characters
    public int lengthOfLongestSubstring(String s) {
        boolean[] arr = new boolean[256];

        int left = 0;
        int right = 0;
        int maxCount = 0;

        while(right < s.length()){
            if(!arr[s.charAt(right)]){
                arr[s.charAt(right)] = true;
                maxCount = Math.max(maxCount,right-left+1);
                right++;
            }
            else{
                arr[s.charAt(left)] = false;
                left++;
            }
        }
        return maxCount;
    }

    //sub array sum equals k    :-- brute force approach
    public int subarraySum(int[] nums, int k) {
        int prefSum[] = new int[nums.length];
        prefSum[0] = nums[0];

        for(int i = 1;i<nums.length;i++){
            prefSum[i] = prefSum[i-1] + nums[i];
        }

        int count = 0;
        for(int i = 0;i<nums.length;i++){
            int currSum = 0;
            for(int j = i;j<nums.length;j++){
                currSum = i == 0?prefSum[j] : prefSum[j]-prefSum[i-1];
                if(currSum == k){
                    count++;
                }
            }
        }
        return count;
    }

    //sub array sum equals k -- optimized approach
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            int remaining = prefixSum - k;

            count += map.getOrDefault(remaining, 0);

            map.put(prefixSum,
                    map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    // Valid Palindrome
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        String newStr = s.toLowerCase();
        while(left < right){
            while(left < right && !Character.isLetterOrDigit(newStr.charAt(left))){
                left++;
            }
            while( left < right && !Character.isLetterOrDigit(newStr.charAt(right))){
                right--;
            }
            if(newStr.charAt(left) != newStr.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    //optimal
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            char l = Character.toLowerCase(s.charAt(left));
            char r = Character.toLowerCase(s.charAt(right));

            if (l != r) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    //Anagrams
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        char arr1[] = s.toCharArray();
        char arr2[] = t.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for(int count : freq){
            if(count != 0){
                return false;
            }
        }

        return true;
    }

    //String Compression
    public int compress(char[] chars) {
        int write = 0;
        int left = 0;
        
        while(left < chars.length){
            char currChar = chars[left];
            int count = 0;
            while(left < chars.length && chars[left] == currChar){
                count++;
                left++;
            }
            chars[write] = currChar;
            write++;

            if(count > 1){
                String s = String.valueOf(count);
                for(int j = 0; j < s.length(); j++){
                    chars[write] = s.charAt(j);
                    write++;
                }
            }
        }
        return write;
    }
    public static void main(String[] args) {
        
    }
}