class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        // Search in 2 d martrix 
        int m= matrix.length;
        int n = matrix[0].length;

        int end= m*n-1;
        int start=0;

        while(end>=start){
            int mid= (end+start)/2;
            int row= mid/n;
            int col= mid%n;

            if(matrix[row][col]==target){
                return true;
            }else if(matrix[row][col]>target){
                end= mid-1;

            }else{
                start=mid+1;
            }
        }

        return false;
        
    }
}
