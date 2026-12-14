import java.util.Collection;

public class ReportUtil<T> {
    public void printItems(Collection<T> items) {
        if (items.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (T item : items) {
            System.out.println(item);
        }
    }
}
