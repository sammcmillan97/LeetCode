public class RotateImage {
    
    public void rotate(int[][] matrix) {
        //transpose
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 1 + i; j < matrix[0].length; j++) {
				int temp = matrix[j][i];
				matrix[j][i] = matrix[i][j];
				matrix[i][j] = temp; 
			}
		}
		
		//reverse each row
		for(int i = 0; i < matrix.length; i++) {
			int l = 0;
			int r = matrix[0].length - 1;
			while(l < r) {
				int temp = matrix[i][r];
				matrix[i][r] = matrix[i][l];
				matrix[i][l] = temp;
				l++;
				r--;
			}
		}
    }
}
