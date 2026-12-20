class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        //====================BETTER===============
        // int m = matrix.length;
        // int n = matrix[0].length;
        
        // for(int i = 0; i < m; i++){

        //     if(matrix[i][0] <= target && target <= matrix[i][n-1]){
        //         return binarySearch(matrix[i], target);
        //     }
        // }


        //=====================OPTIMAL==============
        // int m = matrix.length;
        // int n = matrix[0].length;
        // int l = 0, r = m*n - 1;

        // while(l <= r){

        //     int mid = l + (r - l)/2;

        //     //converting m to matrix coords
        //     int mi = mid / n;
        //     int mj = mid % n;

        //     if(matrix[mi][mj] == target){
        //         return true;
        //     } else if(matrix[mi][mj] < target){
        //         l = mid + 1;
        //     }else {
        //         r = mid - 1;
        //     }
        // }

        // return false;

        int m = matrix.length;
        int n = matrix[0].length;
        int l = 0 , r = m*n - 1;

        while(l <= r){

            int mid = l + (r-l)/2;

            //mapping mid to index
            int mi = mid /n;
            int mj = mid % n;

            if(matrix[mi][mj] == target) return true;
            else if(matrix[mi][mj] < target) l = mid + 1;
            else r = mid - 1;
        }
        return false;
    }

    // public boolean binarySearch(int[] nums, int target) {

    //     int l = 0;
    //     int r = nums.length - 1;
        
    //     while( l <= r){

    //         int mid = l + (r-l)/2;

    //         if(nums[mid] == target) return true;
    //         else if(nums[mid] < target) l = mid + 1;
    //         else r = mid - 1;
    //     }
        
    //     return false;
    // }
}