
class Solution {

    public boolean searchMatrix(int[][] matrix, int target) {

        if (matrix == null || matrix.length == 0 ||
            matrix[0].length == 0) {
            return false;
        }

        int row = binaryMatrixSearch(
            0, matrix.length - 1, target, matrix
        );

        if (row == -1) return false;

        return binarySearch(
            0, matrix[row].length - 1, target, matrix[row]
        );
    }

    public int binaryMatrixSearch(
        int low, int high, int target, int[][] matrix
    ) {

        if (low > high) return -1;

        int mid = low + (high - low) / 2;

        if (target >= matrix[mid][0] &&
            target <= matrix[mid][matrix[mid].length - 1]) {
            return mid;
        }

        if (target < matrix[mid][0]) {
            return binaryMatrixSearch(low, mid - 1, target, matrix);
        }

        return binaryMatrixSearch(mid + 1, high, target, matrix);
    }

    public boolean binarySearch(
        int low, int high, int target, int[] nums
    ) {

        if (low > high) return false;

        int mid = low + (high - low) / 2;

        if (target == nums[mid]) return true;

        if (target < nums[mid]) {
            return binarySearch(low, mid - 1, target, nums);
        }

        return binarySearch(mid + 1, high, target, nums);
    }
}
