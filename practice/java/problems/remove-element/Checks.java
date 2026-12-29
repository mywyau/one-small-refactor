import java.util.Arrays;

class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = new int[]{2, 7, 2, 8, 0};
        int length1 = solution.removeElement(input1, 2);
        expect(3, length1);
        Arrays.sort(input1, 0, length1);
        expect(new int[]{0, 7, 8}, Arrays.copyOf(input1, length1));
        var input2 = new int[]{4, 4};
        int length2 = solution.removeElement(input2, 4);
        expect(0, length2);
        Arrays.sort(input2, 0, length2);
        expect(new int[]{}, Arrays.copyOf(input2, length2));
        var input3 = new int[]{};
        int length3 = solution.removeElement(input3, 1);
        expect(0, length3);
        Arrays.sort(input3, 0, length3);
        expect(new int[]{}, Arrays.copyOf(input3, length3));
        var input4 = new int[]{3};
        int length4 = solution.removeElement(input4, 9);
        expect(1, length4);
        Arrays.sort(input4, 0, length4);
        expect(new int[]{3}, Arrays.copyOf(input4, length4));
    }
}
