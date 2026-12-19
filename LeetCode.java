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
    public static void main(String[] args) {
        
    }
}