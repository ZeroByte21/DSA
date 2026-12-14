public class Sorting{

    //Bubble sort
    public static void BubbleSort(int arr[]){
        for(int i = 0;i<arr.length;i++){
            for(int j = 0;j<arr.length - i;j++){
                //swap
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }
    }

    //Selection Sort
    public static void SelectionSort(int arr[]){
        for(int i = 0;i<arr.length;i++){
            int minpos = i;
            for(int j = i + 1;j<arr.length;j++){
                if(arr[j] < arr[minpos]){
                    minpos = j;
                }
            }
            //swap
            int temp = arr[minpos];
            arr[minpos] = arr[i];
            arr[i] = temp;
        }
    }

    //Insertion Sort using swapping
    public static void InsertionSort(int arr[]){
        for(int i = 1;i<arr.length;i++){
            for(int j = i;j>=1;j--){
                if(arr[j]<arr[j-1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
                else{
                    break;
                }
            }
        }
    }

    //Insertion sort using shifting
    public static void InsertionSort2(int arr[]){
        for(int i = 1;i<arr.length;i++){
            int curr = arr[i];
            int prev = i - 1;
            while(prev >= 0 && arr[prev] > curr){
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
    }

    //Counting Sort
    public static void CountingSort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            largest = Math.max(arr[i],largest);
        }

        //frequency count array
        int count[] = new int[largest + 1];
        for(int i = 0;i<arr.length;i++){
            count[arr[i]]++;
        }
        int j = 0;
        for(int i = 0;i<count.length;i++){
            while(count[i] > 0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void main(String args[]){
        int arr[] = {9,8,7,6,5,4,3,2};
        CountingSort(arr);
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}