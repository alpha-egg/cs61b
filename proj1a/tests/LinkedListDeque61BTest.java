import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.google.common.truth.Truth.assertThat;

public class LinkedListDeque61BTest {

    @Test
    @DisplayName("addFirst and addLast keep order")
    public void testAddOrder() {
        Deque61B<Integer> d = new LinkedListDeque61B<>();
        d.addLast(0);
        d.addLast(1);
        d.addFirst(-1);
        d.addLast(2);
        d.addFirst(-2);
        assertThat(d.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
        assertThat(d.size()).isEqualTo(5);
    }

    @Test
    @DisplayName("new deque is empty")
    public void testEmpty() {
        Deque61B<String> d = new LinkedListDeque61B<>();
        assertThat(d.isEmpty()).isTrue();
        assertThat(d.size()).isEqualTo(0);
        assertThat(d.toList()).isEmpty();
    }

    @Test
    @DisplayName("get returns null outside the range")
    public void testGetBounds() {
        Deque61B<Integer> d = new LinkedListDeque61B<>();
        d.addLast(7);
        d.addLast(8);
        assertThat(d.get(0)).isEqualTo(7);
        assertThat(d.get(1)).isEqualTo(8);
        assertThat(d.get(-1)).isNull();
        assertThat(d.get(2)).isNull();
    }

    @Test
    @DisplayName("getRecursive matches get")
    public void testGetRecursive() {
        LinkedListDeque61B<Integer> d = new LinkedListDeque61B<>();
        for (int i = 0; i < 6; i++) {
            d.addLast(i * 10);
        }
        for (int i = 0; i < 6; i++) {
            assertThat(d.getRecursive(i)).isEqualTo(d.get(i));
        }
        assertThat(d.getRecursive(6)).isNull();
        assertThat(d.getRecursive(-1)).isNull();
    }

    @Test
    @DisplayName("removing from an empty deque returns null")
    public void testRemoveEmpty() {
        Deque61B<Integer> d = new LinkedListDeque61B<>();
        assertThat(d.removeFirst()).isNull();
        assertThat(d.removeLast()).isNull();
        assertThat(d.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("removeFirst and removeLast take from both ends")
    public void testRemoveEnds() {
        Deque61B<Integer> d = new LinkedListDeque61B<>();
        d.addLast(1);
        d.addLast(2);
        d.addLast(3);
        assertThat(d.removeFirst()).isEqualTo(1);
        assertThat(d.removeLast()).isEqualTo(3);
        assertThat(d.removeLast()).isEqualTo(2);
        assertThat(d.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("random operations match ArrayList")
    public void testRandomAgainstArrayList() {
        Deque61B<Integer> d = new LinkedListDeque61B<>();
        List<Integer> ref = new ArrayList<>();
        Random r = new Random(1234);
        for (int step = 0; step < 2000; step++) {
            int op = r.nextInt(4);
            if (op == 0) {
                int v = r.nextInt(100);
                d.addFirst(v);
                ref.add(0, v);
            } else if (op == 1) {
                int v = r.nextInt(100);
                d.addLast(v);
                ref.add(v);
            } else if (op == 2) {
                Integer mine = d.removeFirst();
                Integer expected = ref.isEmpty() ? null : ref.remove(0);
                assertThat(mine).isEqualTo(expected);
            } else {
                Integer mine = d.removeLast();
                Integer expected = ref.isEmpty() ? null : ref.remove(ref.size() - 1);
                assertThat(mine).isEqualTo(expected);
            }
            assertThat(d.size()).isEqualTo(ref.size());
            assertThat(d.toList()).isEqualTo(ref);
        }
    }

    @Test
    @DisplayName("iterator walks the deque in order")
    public void testIterator() {
        LinkedListDeque61B<Integer> d = new LinkedListDeque61B<>();
        d.addLast(2);
        d.addLast(3);
        d.addFirst(1);
        List<Integer> seen = new ArrayList<>();
        for (int x : d) {
            seen.add(x);
        }
        assertThat(seen).containsExactly(1, 2, 3).inOrder();
    }

    @Test
    @DisplayName("equals and toString follow the contents")
    public void testEqualsAndToString() {
        LinkedListDeque61B<Integer> a = new LinkedListDeque61B<>();
        LinkedListDeque61B<Integer> b = new LinkedListDeque61B<>();
        a.addLast(1);
        a.addLast(2);
        b.addFirst(2);
        b.addFirst(1);
        assertThat(a).isEqualTo(b);
        assertThat(a.toString()).isEqualTo("[1, 2]");
    }
}
