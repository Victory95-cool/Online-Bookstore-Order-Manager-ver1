package bookstore.strategy;

import bookstore.models.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MergeSortBooks implements SortingStrategy {
    @Override
    public void sort(List<Book> list, Comparator<Book> comparator) {
        if (list == null || comparator == null) return;
        if (list.size() <= 1) return;
        mergesort(list, 0, list.size() - 1, comparator);
    }

    private void mergesort(List<Book> list, int l, int r, Comparator<Book> comp) {
        if (l >= r) return;
        int m = (l + r) / 2;
        mergesort(list, l, m, comp);
        mergesort(list, m + 1, r, comp);
        merge(list, l, m, r, comp);
    }

    private void merge(List<Book> list, int l, int m, int r, Comparator<Book> comp) {
        List<Book> left = new ArrayList<>(m - l + 1);
        List<Book> right = new ArrayList<>(r - m);
        for (int i = l; i <= m; i++) left.add(list.get(i));
        for (int i = m + 1; i <= r; i++) right.add(list.get(i));
        int i = 0, j = 0, k = l;
        while (i < left.size() && j < right.size()) {
            if (comp.compare(left.get(i), right.get(j)) <= 0) list.set(k++, left.get(i++));
            else list.set(k++, right.get(j++));
        }
        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }
}
