import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

class Solution {
    public String simplifyPath(String path) {
        String[] segments = path.split(Pattern.quote("/"), -1);
        List<String> directories = new ArrayList<>();
        for (String segment : segments) {
            if (segment.equals("..")) {
                if (directories.size() > 0) {
                    directories.remove(directories.size() - 1);
                }
            } else if (!segment.equals("") && !segment.equals(".")) {
                directories.add(segment);
            }
        }
        return "/" + String.join("/", directories);
    }
}
