package exercise

import "strings"

func rolePermissions(role string) string {
	var permissions []string
	switch role {
	case "admin":
		permissions = append(permissions, "admin")
		fallthrough
	case "editor":
		permissions = append(permissions, "write")
		fallthrough
	case "viewer":
		permissions = append(permissions, "read")
	}
	return strings.Join(permissions, ",")
}
