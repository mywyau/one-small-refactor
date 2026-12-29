import java.util.ArrayList;
import java.util.List;

class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = nextTree(1, nextTree(2, null, nextTree(5)), nextTree(3, nextTree(6), nextTree(7)));
        checkLinks(input1, solution.connect(input1));
        var input2 = nextTree(8);
        checkLinks(input2, solution.connect(input2));
        NextTreeNode input3 = null;
        checkLinks(input3, solution.connect(input3));
        var input4 = nextTree(1, nextTree(2, nextTree(3), null), nextTree(4, null, nextTree(5)));
        checkLinks(input4, solution.connect(input4));
    }

    private static NextTreeNode nextTree(int value, NextTreeNode left, NextTreeNode right) {
        return new NextTreeNode(value, left, right);
    }

    private static NextTreeNode nextTree(int value) {
        return new NextTreeNode(value);
    }

    private static void checkLinks(NextTreeNode expectedRoot, NextTreeNode result) {
        expect(expectedRoot, result);
        List<NextTreeNode> level = new ArrayList<>();
        if (result != null) level.add(result);
        while (!level.isEmpty()) {
            List<NextTreeNode> next = new ArrayList<>();
            for (int index = 0; index < level.size(); index++) {
                NextTreeNode current = level.get(index);
                expect(index + 1 < level.size() ? level.get(index + 1) : null, current.next);
                if (current.left != null) next.add(current.left);
                if (current.right != null) next.add(current.right);
            }
            level = next;
        }
    }
}
