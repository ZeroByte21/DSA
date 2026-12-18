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



    public static void main(String[] args) {
        
    }
}