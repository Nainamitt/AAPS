import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int left = 0;
        int right = matrix[0].length - 1;
        int top = 0;
        int bottom = matrix.length - 1;
        int obj = 0;

        List<Integer> ans = new ArrayList<>();

        while (left <= right && top <= bottom) {
            switch (obj) {
                case 0:
                    for (int i = left; i <= right; i++) {
                        ans.add(matrix[top][i]);
                    }
                    top++;
                    break;

                case 1:
                    for (int i = top; i <= bottom; i++) {
                        ans.add(matrix[i][right]);
                    }
                    right--;
                    break;

                case 2:
                    for (int i = right; i >= left; i--) {
                        ans.add(matrix[bottom][i]);
                    }
                    bottom--;
                    break;

                case 3:
                    for (int i = bottom; i >= top; i--) {
                        ans.add(matrix[i][left]);
                    }
                    left++;
                    break;
            }

            obj = (obj + 1) % 4;
        }

        return ans;
    }
}

public class Spiral {
    public static void main(String[] args) {
        Solution sol = new Solution();
        
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        List<Integer> result = sol.spiralOrder(matrix);
        System.out.println(result);
    }
}
