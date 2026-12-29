import java.util.Arrays;

class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = new int[]{-1, -1, -1, 0, 2, 2, 2, 7};
        int length1 = solution.removeDuplicates(input1);
        expect(6, length1);
        expect(new int[]{-1, -1, 0, 2, 2, 7}, Arrays.copyOf(input1, length1));
        var input2 = new int[]{6, 6};
        int length2 = solution.removeDuplicates(input2);
        expect(2, length2);
        expect(new int[]{6, 6}, Arrays.copyOf(input2, length2));
        var input3 = new int[]{};
        int length3 = solution.removeDuplicates(input3);
        expect(0, length3);
        expect(new int[]{}, Arrays.copyOf(input3, length3));
        var input4 = new int[]{1, 2, 3};
        int length4 = solution.removeDuplicates(input4);
        expect(3, length4);
        expect(new int[]{1, 2, 3}, Arrays.copyOf(input4, length4));
    }
}
