import java.util.*;

public class largestRectangle {
    public int largestRectangleArea(int[] heights) {
        int[] ns = NextSmaller(heights);
        int[] ps = PrevSmaller(heights);

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < heights.length; i++) {
            int height = heights[i];
            int width = ns[i] - ps[i] - 1;
            int area = height * width;
            max = Math.max(area, max);
        }
        return max;
    }

    public static int[] NextSmaller(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int[] res = new int[heights.length];

        for (int i = heights.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                res[i] = heights.length;
            } else {
                res[i] = stack.peek();
            }
            stack.push(i);
        }
        return res;
    }

    public static int[] PrevSmaller(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int[] res = new int[heights.length];

        for (int i = 0; i < heights.length; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                res[i] = -1;
            } else {
                res[i] = stack.peek();
            }
            stack.push(i);
        }
        return res;
    }

    public static void main(String[] args) {
        largestRectangle sol = new largestRectangle();
        int[] heights = {2, 1, 5, 6, 2, 3};
        int result = sol.largestRectangleArea(heights);
        System.out.println("Largest Rectangle Area: " + result);
    }
}
