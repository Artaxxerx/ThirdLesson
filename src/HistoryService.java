import java.util.List;
import java.util.Random;

public class HistoryService {

    public static void addOperation(List<Integer> operations) {
        for (int i = 0; i <= 8; i++) {
            operations.add(i);
        }
    }

    public static void lastOperation (List<Integer> operations) {
        List<Integer> lastOperations = operations.subList(operations.size() - 5, operations.size());
        System.out.println(lastOperations);
    }

    public static void removeLast(List<Integer> operations) {
        System.out.println("Удалена операция: " + operations.get(operations.size() - 1));
        operations.remove(operations.size() - 1);
    }
}
