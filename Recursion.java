public class Recursion {

    //print numbers from n to 1
    public static void print_nto1(int n){
        //base case
        if(n == 1){
            System.out.println(n);
            return;
        }
        //logic
        System.out.println(n);
        print_1ton(n-1);
    }

    //print 1 to n
    public static void print_1ton(int n){
        //base case
        if(n == 0){
            return;
        }
        //logic
        print_1ton(n-1);
        System.out.println(n);
    }

    //print factorial of n
    public static int fact(int n){
        //base case
        if(n==1){
            return 1;
        }
        //logic
        return n * fact(n-1);
    }

    //print sum of n natural numbers
    public static int sum(int n){
        //base case
        if(n == 1){
            return n;
        }
        //logic
        return n + sum(n-1);
    }

    //print Nth fibonacci number
    public static int fib(int n){
        //base case
        if(n == 1){
            return 0;
        }
        else if(n == 2 || n == 3){
            return 1;
        }
        //logic
        return fib(n-1) + fib(n-2);
    }

    //fibonacci using while loop
    public static int fib2(int n){
        int first = 0;
        int second = 1;
        

        while(n > 1){
            int next = first + second;
            first = second;
            second = next;
            n--;
        }
        return first;
    }

    //check if a given array is sorted
    public static boolean check_sorted(int arr[],int i){
        //base case 
        if(i == arr.length-1){
            return true;
        }
        //main logic
        if(arr[i] > arr[i+1]){
            return false;
        }
        return check_sorted(arr, i+1);
    }

    //find the first ocurrence of an element in array
    public static int find_occur(int arr[],int target,int i){
        //base case
        if(i == arr.length){
            return -1;
        }
        //main logic
        if(arr[i] == target){
            return i;
        }
        return find_occur(arr, target, i+1);
    }


    //find last occurrence of an element in array
    public static int find_lastoccur(int arr[],int target,int i){
        //base case
        if(i == arr.length){
            return -1;
        }
        //main logic
        int fn = find_lastoccur(arr, target, i+1);
        if(fn == -1 && arr[i] == target){
            return i;
        }
        return fn;
    }

    //print x to the power n
    public static int print_xton(int x,int n){
        //base case
        if(n == 1){
            return x;
        }
        //logic
        return x * print_xton(x, n-1);
    }

    //optimized exponentiation
    public static int print_xton2(int x,int n){
        //base case
        if(n == 0){
            return 1;
        }
        //logic
        int h = print_xton2(x,n/2);
        if((n%2) != 0){
            return x * h * h;
        }
        return h * h;
    }

    //Tilling Problem
    public static int tilling_prob(int n){
        //base case
        if(n == 1 || n == 2){
            return n;
        }
        //logic
        return tilling_prob(n-1) + tilling_prob(n-2);
    }

    //Remove duplicates from a string
    public static void remove(String str,int idx,StringBuilder newStr,boolean map[]){
        //base case
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        //logic
        char currChar = str.charAt(idx);
        if(map[currChar - 'a'] == true){
            remove(str,idx+1,newStr,map);
        }
        else{
            map[currChar - 'a'] = true;
            remove(str, idx+1, newStr.append(currChar), map);
        }
    }

    //Friends Pairing Problem
    public static int pairing(int n){
        //base case
        if(n == 1 || n == 2){
            return n;
        }
        //logic
        int single = pairing(n-1);
        int pair = (n-1) * pairing(n-2);

        return single +  pair;
    }

    //print binary string without consecutive ones of size N
    public static void binaryString(int n,int lastPlaced,String newStr){
        //base case
        if(n == 0){
            System.out.println(newStr);
            return;
        }
        //main logic
        binaryString(n-1, 0, newStr+"0");
        if(lastPlaced == 0){
            binaryString(n-1, 1, newStr+"1");
        }
    }
    public static void main(String args[]){
        binaryString(3, 0, "");
    }
}
