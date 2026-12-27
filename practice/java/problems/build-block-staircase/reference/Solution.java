class Solution {
    public int completeRows(int blocks) {
        int rows = 0;
        int nextRow = 1;
        while (blocks >= nextRow) {
            blocks -= nextRow;
            rows++;
            nextRow++;
        }
        return rows;
    }
}
