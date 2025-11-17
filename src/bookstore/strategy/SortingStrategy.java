package bookstore.strategy;

import bookstore.models.Book;

import java.util.Comparator;
import java.util.List;

public interface SortingStrategy {
    void sort(List<Book> list, Comparator<Book> comparator);
}
