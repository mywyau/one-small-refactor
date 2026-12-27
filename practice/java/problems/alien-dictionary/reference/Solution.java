class Solution {
    public String alienOrder(String[] words) {
        int zero = (int) 'a';
        boolean[] seen = new boolean[26];
        boolean[][] edges = new boolean[26][26];
        int[] incoming = new int[26];
        int total = 0;
        for (String word : words) {
            for (int index = 0; index < word.length(); index++) {
                int letter = (int) word.charAt(index) - zero;
                if (!seen[letter]) {
                    seen[letter] = true;
                    total += 1;
                }
            }
        }
        for (int index = 1; index < words.length; index++) {
            String first = words[index - 1];
            String second = words[index];
            int shared = 0;
            int width = Math.min(first.length(), second.length());
            while (shared < width && first.charAt(shared) == second.charAt(shared)) {
                shared += 1;
            }
            if (shared == width) {
                if (first.length() > second.length()) {
                    return "";
                }
            } else {
                int earlier = (int) first.charAt(shared) - zero;
                int later = (int) second.charAt(shared) - zero;
                if (!edges[earlier][later]) {
                    edges[earlier][later] = true;
                    incoming[later] += 1;
                }
            }
        }
        int[] queue = new int[total];
        int next = 0;
        for (int letter = 0; letter < 26; letter++) {
            if (seen[letter] && incoming[letter] == 0) {
                queue[next] = letter;
                next += 1;
            }
        }
        int read = 0;
        char[] result = new char[total];
        while (read < next) {
            int letter = queue[read];
            result[read] = (char) (zero + letter);
            read += 1;
            for (int later = 0; later < 26; later++) {
                if (edges[letter][later]) {
                    incoming[later] -= 1;
                    if (incoming[later] == 0) {
                        queue[next] = later;
                        next += 1;
                    }
                }
            }
        }
        if (next != total) {
            return "";
        }
        return new String(result, 0, result.length - 0);
    }
}
