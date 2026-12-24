public class Basic{

    //Linear Search
    public static int Linear_Search(int arr[],int target){
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }   

    //Find Largest in an array
    public static int Largest_in_arr(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }
        return largest;
    }

    //Binary Search
    public static int Binary_Search(int arr[],int target){
        int first = 0;
        int last = arr.length - 1;

        while(first <= last){
            int mid = first + (last - first)/2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] > target){
                last = mid - 1;
            }
            else{
                first = mid + 1;
            }
        }
        return -1;
    }

    // Reverse the array
    public static void Reverse_arr(int arr[]){
        int first = 0;
        int last = arr.length - 1;
        while(first < last){
            //swap
            int temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;
            first++;
            last--;
        }
    }

    //Print the pairs in an array
    public static void Pairs_in_arr(int arr[]){
        for(int i = 0;i<arr.length;i++){
            for(int j = i + 1;j<arr.length;j++){
                System.out.print("("+arr[i]+","+arr[j]+")");
            }
        }
    }

    //Print Subaarray
    public static void Subarray(int arr[]){
        for(int i = 0;i<arr.length;i++){
            for(int j = i;j<arr.length;j++){
                for(int k = i;k<=j;k++){
                    System.out.print(arr[k]);
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    //Max Subarray Sum --brute force
    public static int Max_Sub_Sum1(int arr[]){
        int max_sum = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            for(int j = i;j<arr.length;j++){
                int currsum = 0;
                for(int k = i;k<=j;k++){
                    currsum += arr[k];
                }
                if(max_sum < currsum){
                    max_sum = currsum;
                }
            }
        }
        return max_sum;
    }

    //Max Subarray sum using prefix array
    public static int Max_Sub_Sum2(int arr[]){
        int[] prefix_arr = new int[arr.length];
        prefix_arr[0] = arr[0];
        for(int i = 1;i<arr.length;i++){
            prefix_arr[i] = prefix_arr[i-1] + arr[i];
        }

        //logic
        int max_sum = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            for(int j = i;j<arr.length;j++){
                int currsum = i == 0?arr[j]:arr[j] - arr[i-1];
                if(max_sum < currsum){
                    max_sum = currsum;
                }
            }
        }
        return max_sum;
    }

    //Kadanes Algorithm
    public static int Max_Sub_Sum3(int arr[]){
        int max_sum = Integer.MIN_VALUE;
        int cs = 0;
        for(int i = 0;i<arr.length;i++){
            cs += arr[i];
            if(max_sum < cs){
                max_sum = cs;
            }
            if(cs < 0){
                cs = 0;
            }
        }
        return max_sum;
    }

    //Trapping Rainwater    brute force
    public static int Trapping_Rainwater(int arr[]){
        //Left max array
        int Leftmax[] = new int[arr.length];
        Leftmax[0] = arr[0];

        for(int i = 1;i<arr.length;i++){
            Leftmax[i] = Math.max(Leftmax[i-1],arr[i]);
        } 

        //Right max array
        int Rightmax[] = new int[arr.length];
        int n = arr.length - 1;
        Rightmax[n] = arr[n];
        for(int i = n-1;i>=0;i--){
            Rightmax[i] = Math.max(Rightmax[i+1],arr[i]);
        }

        //logic
        int Trappedwater = 0;
        for(int i = 1;i<arr.length-1;i++){
            int min = Math.min(Leftmax[i],Rightmax[i]);
            int barheight = arr[i];
            Trappedwater += (min - barheight);
        }

        return Trappedwater;
    }

    //Buy and Sell stock
    public static int BuyAndSellStock(int arr[]){
        int boughtprice = arr[0];
        int maxProfit = 0;
        for(int i = 1;i<arr.length;i++){
            if(arr[i] > boughtprice){
                maxProfit = Math.max(maxProfit,arr[i]-boughtprice);
            }
            else{
                boughtprice = arr[i];
            }
        }
        return maxProfit;
    }

        //array containing bars with most water
        public static int maxVolume(int height[]){
            int first = 0;
            int last = height.length - 1;
            int maxWater = 0;

            while(first < last){
                int currWater = (last - first) * (Math.min(height[last],height[first]));
                maxWater = Math.max(currWater,maxWater);
                if(height[first] < height[last]){
                    first++;
                }
                else{
                    last--;
                }
            }
            return maxWater;
        }

        //Find that one element which appears only one time while every other element appears twice
        public static int get_elem(int arr[]){
            int result = 0;
            for(int i = 0;i<arr.length;i++){
                result = result ^ arr[i];
            }
            return result;
        }
    public static void main(String agrs[]){
        int arr[] = {4, 2, 0, 6, 3, 2, 5};
        int result = Trapping_Rainwater(arr);
        System.out.println(result);
    }
}
