public class TwoD_Array{

    public static void Spiral_Matrix(int arr[][]){
        int first_row = 0;
        int first_col = 0;
        int last_row = arr.length - 1;
        int last_col = arr[0].length-1;

        while(first_col <= last_col && first_row <= last_row){
            //top
            for(int i = first_col;i<=last_col;i++){
                System.out.print(arr[first_row][i]+" ");
            }

            //right
            for(int i = first_row + 1;i<=last_row;i++){
                System.out.print(arr[i][last_col] + " ");
            }

            //bottom
            for(int i = last_col-1;i>=first_col;i--){
                System.out.print(arr[last_row][i]+ " ");
            }

            //left
            for(int i = last_row - 1;i>first_row;i--){
                System.out.print(arr[i][first_col] + " ");
            }

            first_row++;
            first_col++;
            last_col--;
            last_row--;
        }
    }

    public static int Diagonal_Sum(int arr[]){
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum += arr[i][i];
            if(i != (matrix.length - i-1)){
                sum += arr[i][matrix.length-i-1];
            }
        }
        return sum;
    }

    public static boolean Search_Sorted_Matrix(int arr[][],int target){
        int row = 0;
        int col = matrix[0].length-1;

        while(){
            if(arr[row][col] == target){
                return true;
            }
            else if(arr[row][col] < target){
                row++;
            }
            else{
                col--;
            }
        }
    }

    
    public static void main(String args[]){
        int[][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        Spiral_Matrix(arr);
    }
}