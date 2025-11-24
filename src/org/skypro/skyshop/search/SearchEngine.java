package org.skypro.skyshop.search;

import java.util.*;

public class SearchEngine {
    public Set<Searchable> catalog; // массив
    private int currentSize = 0;  // переменная счетчик

    public static final Comparator<Searchable> SEARCHABLE_COMPARATOR =
            (a, b) -> {
                int lengthDiff = Integer.compare(b.getName().length(), a.getName().length());
                if (lengthDiff != 0) {
                    return lengthDiff;
                }
                return a.getName().compareTo(b.getName());
            };

    public SearchEngine(int capacity) {
        this.catalog = new HashSet<Searchable>();
    }

    public void add(Searchable item) {
        catalog.add( item);
    }

    public Set<Searchable> search(String query) {
        Set<Searchable> result = new TreeSet<>();

        for (Searchable item : catalog) {
            if (item.getName().contains(query)) {
                result.add(item);
            }
        }
        return result;
    }

    private int countOccurrences(String text, String sub) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(sub, index)) != -1) {
            count++;
            index += sub.length();
        }
        return count;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SearchEngine that = (SearchEngine) o;
        return currentSize == that.currentSize && Objects.equals(catalog, that.catalog);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalog, currentSize);
    }
}
