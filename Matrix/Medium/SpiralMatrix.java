package Matrix.Medium;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    
    public List<Integer> spiralOrder(int[][] matrix) {
        
        List<Integer> returnValues = new ArrayList<>();
        int horizontalMovement = matrix[0].length - 1;
        int verticalMovment = matrix.length - 1; 

        int row = 0;
        int column = 0;

        int centrRow = matrix.length / 2;
        int centreColumn = matrix[0].length / 2;
        
        while(row != centrRow && column != centreColumn) {
            
            //Right
            while(column < horizontalMovement) {
                returnValues.add(matrix[row][column]);
                column++;
            }

            //Down
            while(row < verticalMovment) {
                returnValues.add(matrix[row][column]);
                row++;
            }

            //Left
            for(int i = horizontalMovement; i > 0; i--) {
                returnValues.add(matrix[row][column]);
                column--;
            }

            //Right
            for(int i = verticalMovment; i > 0; i--) {
                returnValues.add(matrix[row][column]);
                row--;
            }

            row++;
            column++;

            horizontalMovement--;
            verticalMovment--;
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
