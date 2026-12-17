public class BitOperations{

    public static String check_odd_even(int num){
        String result = (num & 1) == 1? "ODD":"EVEN";
        return result;
    }

    //get ith bit
    public static int get_ith_bit(int num,int i){
        int bitmask = 1<<i;
        if((num & bitmask) == 0){
            return 0;
        }
        else{
            return 1;
        }
    }

    //set ith bit
    public static int set_ith_bit(int num,int i){
        int bitmask = 1<<i;
        return num | bitmask;
    }

    //clear ith bit
    public static int clear_ith_bit(int num,int i){
        int bitmask = ~(1<<i);
        return num & bitmask;
    }

    //clear last i bits
    public static int clear_last_ibits(int num,int i){
        int bitmask = (~0)<<i;
        return num & bitmask;
    }

    //clear range of bits
    public static int clear_range_ofbits(int num,int i,int j){
        int a = ((~0)<<(j+1));
        int b = (1<<i)-1;
        int bitmask = a |b;
        return num & bitmask;
    }

    //check if a number is power of 2 or not
    public static boolean check_powerof2(int num){
        if((num & (num - 1)) == 0){
            return true;
        }
        else{
            return false;
        }
    }

    //count set bits in a number
    public static int count_setbits(int num){
        int count = 0;
        while(num != 0){
            if((num & 1) == 1){
                count++;
            }
            num = num>>1;
        }
        return count;
    }

    //fast exponentiation
    public static int fast_exp(int num,int power){
        int ans = 1;
        while(power > 0){
            if((power & 1) != 0){
                ans = ans * num;
            }
            num = num * num;
            power = power >> 1;
        }
        return ans;
    }
    public static void main(String[] args) {
        int result = fast_exp(2,6);
        System.out.println(result);
    }   
}