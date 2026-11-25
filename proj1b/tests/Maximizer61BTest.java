import deque.ArrayDeque61B;
import deque.Maximizer61B;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static com.google.common.truth.Truth.assertThat;

public class Maximizer61BTest {

    @Test
    @DisplayName("max follows natural order")
    public void testNaturalOrder() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        d.addLast(5);
        d.addLast(12);
        d.addLast(17);
        d.addLast(3);
        assertThat(Maximizer61B.max(d)).isEqualTo(17);
    }

    @Test
    @DisplayName("max follows a comparator")
    public void testComparator() {
        ArrayDeque61B<String> d = new ArrayDeque61B<>();
        d.addLast("aa");
        d.addLast("bbbb");
        d.addLast("c");
        assertThat(Maximizer61B.max(d, Comparator.comparingInt(String::length))).isEqualTo("bbbb");
        assertThat(Maximizer61B.max(d, Comparator.comparingInt(String::length).reversed())).isEqualTo("c");
    }

    @Test
    @DisplayName("max returns null for an empty iterable")
    public void testEmpty() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        assertThat(Maximizer61B.max(d)).isNull();
        assertThat(Maximizer61B.max(d, Comparator.naturalOrder())).isNull();
    }

    @Test
    @DisplayName("max works with a custom comparator")
    public void testCustomComparator() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        d.addLast(21);
        d.addLast(14);
        d.addLast(33);
        Comparator<Integer> byLastDigit = Comparator.comparingInt(x -> x % 10);
        assertThat(Maximizer61B.max(d, byLastDigit)).isEqualTo(14);
    }
}
