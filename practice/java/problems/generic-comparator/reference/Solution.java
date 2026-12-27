import java.util.Comparator;

class Solution {
    public <T> T higher(T first, T second, Comparator<T> compare) {
        return compare.compare(first, second) >= 0 ? first : second;
    }
}
