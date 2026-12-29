class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = tree(4, tree(2, tree(1), tree(3)), tree(6, null, tree(7)));
        solution.flatten(input1);
        treeEq(tree(4, null, tree(2, null, tree(1, null, tree(3, null, tree(6, null, tree(7)))))), input1);
        var input2 = tree(2, tree(1), null);
        solution.flatten(input2);
        treeEq(tree(2, null, tree(1)), input2);
        TreeNode input3 = null;
        solution.flatten(input3);
        treeEq(null, input3);
        var input4 = tree(5);
        solution.flatten(input4);
        treeEq(tree(5), input4);
    }
}
