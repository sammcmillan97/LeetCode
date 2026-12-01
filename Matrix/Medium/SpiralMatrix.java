package Matrix.Medium;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    

    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> returnValues = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // Right
            for (int column = left; column <= right; column++) {
                returnValues.add(matrix[top][column]);
            }
            top++;

            // Down
            for (int row = top; row <= bottom; row++) {
                returnValues.add(matrix[row][right]);
            }
            right--;

            // Left
            if (top <= bottom) {
                for (int column = right; column >= left; column--) {
                    returnValues.add(matrix[bottom][column]);
                }
                bottom--;
            }

            // Up
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    returnValues.add(matrix[row][left]);
                }
                left++;
            }
        }

        return returnValues;
    }


    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        SpiralMatrix s = new SpiralMatrix();
        System.out.println(s.spiralOrder(matrix));
    }

}
