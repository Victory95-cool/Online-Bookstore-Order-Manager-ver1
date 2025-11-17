package bookstore.strategy;

import bookstore.models.Book;

import java.util.Comparator;
import java.util.List;

public class QuickSortBooks implements SortingStrategy {
    @Override
    public void sort(List<Book> list, Comparator<Book> comparator) {
        if (list == null || comparator == null) return;
        quicksort(list, 0, list.size() - 1, comparator);
    }

    private void quicksort(List<Book> list, int low, int high, Comparator<Book> comp) {
        if (low < high) {
            int p = partition(list, low, high, comp);
            quicksort(list, low, p - 1, comp);
            quicksort(list, p + 1, high, comp);
        }
    }

    private int partition(List<Book> list, int low, int high, Comparator<Book> comp) {
        Book pivot = list.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (comp.compare(list.get(j), pivot) <= 0) {
                i++;
                Book tmp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, tmp);
            }
        }
        Book tmp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, tmp);
        return i + 1;
    }
}
