package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "read", rolePermissions("viewer"))
	expect(t, "write,read", rolePermissions("editor"))
	expect(t, "admin,write,read", rolePermissions("admin"))
	expect(t, "", rolePermissions("guest"))
	expect(t, "", rolePermissions(""))
}
