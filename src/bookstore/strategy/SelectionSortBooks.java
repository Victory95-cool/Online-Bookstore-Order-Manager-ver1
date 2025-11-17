package bookstore.strategy;

import bookstore.models.Book;

import java.util.Comparator;
import java.util.List;

public class SelectionSortBooks implements SortingStrategy {
    @Override
    public void sort(List<Book> list, Comparator<Book> comparator) {
        if (list == null || comparator == null) return;
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(list.get(j), list.get(min)) < 0) min = j;
            }
            if (min != i) {
                Book tmp = list.get(i);
                list.set(i, list.get(min));
                list.set(min, tmp);
            }
        }
    }
}
