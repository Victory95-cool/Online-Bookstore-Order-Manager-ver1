package bookstore.benchmark;

import bookstore.models.Book;
import bookstore.strategy.InsertionSortBooks;
import bookstore.strategy.SelectionSortBooks;
import bookstore.strategy.MergeSortBooks;
import bookstore.strategy.QuickSortBooks;
import bookstore.strategy.SortingStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class BenchmarkSorts {

    private static List<Book> generateBooks(int n, Random rnd) {
        List<Book> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            double price = rnd.nextDouble() * 1000.0;
            Book b = new Book("BK" + i, "Title" + i, "Author" + i, price, 10);
            list.add(b);
        }
        return list;
    }

    private static List<Book> copyBooks(List<Book> src) {
        List<Book> copy = new ArrayList<>(src.size());
        for (Book b : src) {
            copy.add(new Book(b.getBookId(), b.getDetails(), "author", b.getPrice(), b.getQuantity()));
        }
        return copy;
    }

    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 5000}; // adjust as desired
        Random rnd = new Random(12345);

        SortingStrategy[] algos = new SortingStrategy[] {
                new InsertionSortBooks(),
                new SelectionSortBooks(),
                new QuickSortBooks(),
                new MergeSortBooks()
        };
        String[] names = {"Insertion", "Selection", "Quick", "Merge"};
        Comparator<Book> cmp = Comparator.comparingDouble(Book::getPrice);

        for (int n : sizes) {
            System.out.println("=== n = " + n + " ===");
            List<Book> base = generateBooks(n, rnd);
            for (int i = 0; i < algos.length; i++) {
                List<Book> data = new ArrayList<>(base.size());
                // deep copy minimal: preserve price ordering
                for (int j = 0; j < base.size(); j++) {
                    Book b = base.get(j);
                    data.add(new Book(b.getBookId(), "Title" + j, b.getAuthor(), b.getPrice(), b.getQuantity()));
                }

                long t0 = System.currentTimeMillis();
                algos[i].sort(data, cmp);
                long t1 = System.currentTimeMillis();
                System.out.printf("%-10s : %d ms%n", names[i], (t1 - t0));
            }
            System.out.println();
        }
    }
}
