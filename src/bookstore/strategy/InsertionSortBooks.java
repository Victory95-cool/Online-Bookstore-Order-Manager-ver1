package bookstore.strategy;

import bookstore.models.Book;

import java.util.Comparator;
import java.util.List;

public class InsertionSortBooks implements SortingStrategy {
    @Override
    public void sort(List<Book> list, Comparator<Book> comparator) {
        if (list == null || comparator == null) return;
        for (int i = 1; i < list.size(); i++) {
            Book key = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }
}
