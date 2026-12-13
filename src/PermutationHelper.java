import java.util.ArrayList;
import java.util.function.Consumer;

/**
 * Recursive algorithm based on:
 * <a href="https://www.baeldung.com/java-array-permutations">
 * Permutations of an Array in Java</a>
 */
public class PermutationHelper {

    public static <T> void forAllPermutationsRecursive(
            int n, ArrayList<T> elements, Consumer<ArrayList<T>> permutationConsumer) {

        if (n == 1) {
            permutationConsumer.accept(elements);
        } else {
            for (int i = 0; i < n - 1; i++) {
                forAllPermutationsRecursive(n - 1, elements, permutationConsumer);
                if (n % 2 == 0) {
                    swap(elements, i, n - 1);
                } else {
                    swap(elements, 0, n - 1);
                }
            }
            forAllPermutationsRecursive(n - 1, elements, permutationConsumer);
        }
    }

    private static <T> void swap(ArrayList<T> elements, int a, int b) {
        T tmp = elements.get(a);
        elements.set(a, elements.get(b));
        elements.set(b, tmp);
    }

}
