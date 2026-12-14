package lab06;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

interface Sortable {
    void sort();
}

class IntArraySortable implements Sortable {
    private final int[] data;

    public IntArraySortable(int[] data) {
        this.data = Arrays.copyOf(data, data.length);
    }

    @Override
    public void sort() {
        Arrays.sort(data);
    }

    public String format() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(data[i]);
        }
        return sb.toString();
    }
}

class StringListSortable implements Sortable {
    private final List<String> items;

    public StringListSortable(List<String> items) {
        this.items = new ArrayList<>(items);
    }

    @Override
    public void sort() {
        Collections.sort(items);
    }

    public String format() {
        return String.join(" ", items);
    }
}

public class Exercise08Demo {
    public static void main(String[] args) {
        IntArraySortable ints = new IntArraySortable(new int[]{3, 1, 2});
        System.out.println("ints before: " + ints.format());
        ints.sort();
        System.out.println("ints after: " + ints.format());

        StringListSortable strings = new StringListSortable(List.of("pear", "apple", "fig"));
        System.out.println("strings before: " + strings.format());
        strings.sort();
        System.out.println("strings after: " + strings.format());
    }
}