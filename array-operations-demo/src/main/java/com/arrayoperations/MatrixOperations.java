package com.arrayoperations;

public class MatrixOperations {
	//Transpose of Matrix in Java
	public static void transpose(int[][] matrix) {
		int n=matrix.length;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<matrix[i].length;j++) {
				int temp=matrix[i][j];
				matrix[i][j]=matrix[j][i];
				matrix[j][i]=temp;
			}
		}
	}
	
	//To print the diagonal of the matrix
	public static void printMatrixDiagonal(int[][] matrix) {
		for(int i=0;i<matrix.length;i++) {
			System.out.println(matrix[i][i] + " ");
		}
		System.out.println();
	}
	
	//Rotation of matrix by 90-degree clockwise
	public static void rotate90ClockWise(int[][] matrix) {
		transpose(matrix);
		for(int[] row:matrix) {
			reverseRow(row);
		}
	}
	
	//Function to reverse the rows the matrix
	private static void reverseRow(int[] row) {
		int left=0, right=row.length-1;
		while(left<right) {
			int temp = row[left];
			row[left++] = row[right];
			row[right--] = temp;
		}
	}
	
	//Functions to print the matrix
	public static void printMatrix(int[][] matrix) {
		for(int[] row:matrix) {
			for(int val:row) {
				System.out.print(val+" ");
			}
			System.out.println();
			
		}
	}
	
	 // Matrix Addition
    public static int[][] addMatrices(int[][] A, int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        }

        return result;
    }

    // Matrix Multiplication
    public static int[][] multiplyMatrices(int[][] A, int[][] B) {
        int rowsA = A.length;
        int colsA = A[0].length;
        int colsB = B[0].length;
        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }
    
    
    
    

	
	//Runner code as called the driver code
	public static void main(String[] args) {
		int[][] matrix= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		 int[][] matrix2 = {
		            {9, 8, 7},
		            {6, 5, 4},
		            {3, 2, 1}
		 };
		 
		//Print the original matrix
		System.out.println("Original Matrix: ");
		printMatrix(matrix);
		
		//Print the transpose matrix as it is
		System.out.println("Transpose:");
		transpose(matrix);
		printMatrix(matrix);
		
		//Print the diagonal of the matrix as it is
		System.out.println("Matrix Diagonal: ");
		printMatrixDiagonal(matrix);
		
		//Print the 90-degree clockwise rotated matrix
		System.out.println("90-degree clockwise matrix: ");
		rotate90ClockWise(matrix);
		printMatrix(matrix);
		
		//Print the Reversed matrix
		System.out.println("Reversed each row: ");
		for(int[] row:matrix) {
			reverseRow(row);
		}
		printMatrix(matrix);
		
		//Addition of two martrices
		System.out.println("Addition of A and B:");
        int[][] sum = addMatrices(matrix, matrix2);
        printMatrix(sum);

        //Multiplication of two matrices
        System.out.println("Multiplication of A and B:");
        int[][] product = multiplyMatrices(matrix, matrix2);
        printMatrix(product);
	}

}
