package exercise

import "strings"

func simplifyPath(path string) string {
	segments := strings.Split(path, "/")
	directories := []string{}
	for _, segment := range segments {
		if segment == ".." {
			if len(directories) > 0 {
				directories = directories[:len(directories)-1]
			}
		} else if segment != "" && segment != "." {
			directories = append(directories, segment)
		}
	}
	return "/" + strings.Join(directories, "/")
}
