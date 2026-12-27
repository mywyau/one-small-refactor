import java.util.ArrayList;
import java.util.List;

class Codec {
    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for (String value : strs) {
            encoded.append(value.length()).append(':').append(value);
        }
        return encoded.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int cursor = 0;
        while (cursor < s.length()) {
            int separator = s.indexOf(':', cursor);
            int length = Integer.parseInt(s.substring(cursor, separator));
            int start = separator + 1;
            cursor = start + length;
            result.add(s.substring(start, cursor));
        }
        return result;
    }
}
