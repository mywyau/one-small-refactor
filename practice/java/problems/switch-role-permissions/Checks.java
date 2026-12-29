class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("read", solution.rolePermissions("viewer"));
        expect("write,read", solution.rolePermissions("editor"));
        expect("admin,write,read", solution.rolePermissions("admin"));
        expect("", solution.rolePermissions("guest"));
        expect("", solution.rolePermissions(""));
    }
}
