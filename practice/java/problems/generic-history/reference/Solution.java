import java.util.ArrayList;
import java.util.List;

class History<T> {
    private final List<T> entries = new ArrayList<>();

    public void add(T value) {
        entries.add(value);
    }

    public T get(int index) {
        return entries.get(index);
    }

    public int size() {
        return entries.size();
    }
}
