import java.util.Arrays;

public class Row_Col_Matrix {
    static int[] search(int[][] matrix, int target){
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[]{-1, -1};
        }
        int r = 0;
        int c = matrix[0].length - 1; // Fixed to use column count

        while(r  < matrix.length && c >= 0){
            if(matrix[r][c] == target){
                return new int[]{r ,c};
            }
            if(matrix[r][c] < target){
                r++;
            }else{
                c--;
            }
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int[][] m = {
                {12,20,30,40},
                {15,25,35,40},
                {28,29,37,49},
                {33,34,38,50},
        };
        int[] ans = search(m , 37);
        System.out.println(Arrays.toString(ans));
    }
}

