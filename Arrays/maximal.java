import java.util.*;

class maximal {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) {
            return 0;
        }

        int[] heights = new int[matrix[0].length];
        int largest = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                int val = matrix[i][j] - '0'; // char to int convert
                if (val == 0) {
                    heights[j] = 0;
                } else {
                    heights[j] += val;
                }
            }
            int maxArea = largestRectangleArea(heights);
            largest = Math.max(largest, maxArea);
        }
        return largest;
    }

    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int max = 0;

        for (int i = 0; i <= heights.length; i++) {
            int element = (i == heights.length) ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] > element) {
                int h = heights[stack.pop()];
                int ps = (stack.isEmpty()) ? -1 : stack.peek();
                int w = i - ps - 1;
                max = Math.max(max, h * w);
            }
            stack.push(i);
        }
        return max;
    }

    public static void main(String[] args) {
        maximal sol = new maximal();
        char[][] matrix = {
            {'1','0','1','0','0'},
            {'1','0','1','1','1'},
            {'1','1','1','1','1'},
            {'1','0','0','1','0'}
        };

        System.out.println("Maximal Rectangle Area: " + sol.maximalRectangle(matrix));
    }
}
