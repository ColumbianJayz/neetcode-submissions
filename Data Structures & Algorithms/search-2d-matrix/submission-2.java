class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        /*
        my idea is that given the fact that the first item of each row is greater than the first item of the previous row. We can compare the target against those first items. 
    BUT WAIIITTTT  if the last item > target and the target is not < first item, then we're in the right window.
        */
        int ROWS = matrix.length;
        int COLS = matrix[0].length;

        int top = 0;
        int bot = ROWS - 1;

        while(top <= bot){
            int row = (top + bot) / 2; //middle row;

            if(target > matrix[row][COLS - 1 ]){
                top = row + 1;
            }else if(target < matrix[row][0]){
                bot = row - 1;
            }else{
                break;
            }
        }

        if(!(top <= bot)){
            return false;
        }
        int row = (top + bot) / 2;
        int left = 0;
        int right = COLS-1;

        while(left <= right) {
            int middle = (left + right) / 2;

            if(target > matrix[row][middle]){
                left = middle + 1;
            }else if (target < matrix[row][middle]){
                right = middle - 1;
            }else{
                return true;
            }
        }
        return false;
    }
}
