import java.util.ArrayList;
import java.util.List;

class Solution {
    public String rolePermissions(String role) {
        List<String> permissions = new ArrayList<>();
        switch (role) {
            case "admin":
                permissions.add("admin");
                // Fall through to inherit editor permissions.
            case "editor":
                permissions.add("write");
                // Fall through to inherit viewer permissions.
            case "viewer":
                permissions.add("read");
                break;
            default:
                break;
        }
        return String.join(",", permissions);
    }
}
