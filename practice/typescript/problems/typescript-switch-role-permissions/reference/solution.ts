export class Solution {
  rolePermissions(role: string): string {
    const permissions: string[] = [];
    switch (role) {
      case "admin":
        permissions.push("admin");
        // Fall through to inherit editor permissions.
      case "editor":
        permissions.push("write");
        // Fall through to inherit viewer permissions.
      case "viewer":
        permissions.push("read");
        break;
    }
    return permissions.join(",");
  }
}
