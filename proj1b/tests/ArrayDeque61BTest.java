import deque.ArrayDeque61B;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.google.common.truth.Truth.assertThat;

public class ArrayDeque61BTest {

    @Test
    @DisplayName("addFirst and addLast keep order")
    public void testAddOrder() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        d.addLast(1);
        d.addLast(2);
        d.addFirst(0);
        d.addFirst(-1);
        assertThat(d.toList()).containsExactly(-1, 0, 1, 2).inOrder();
        assertThat(d.size()).isEqualTo(4);
    }

    @Test
    @DisplayName("new deque is empty")
    public void testEmpty() {
        ArrayDeque61B<String> d = new ArrayDeque61B<>();
        assertThat(d.isEmpty()).isTrue();
        assertThat(d.size()).isEqualTo(0);
        assertThat(d.toList()).isEmpty();
    }

    @Test
    @DisplayName("get returns null outside the range")
    public void testGetBounds() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        d.addLast(4);
        d.addLast(5);
        assertThat(d.get(0)).isEqualTo(4);
        assertThat(d.get(1)).isEqualTo(5);
        assertThat(d.get(-1)).isNull();
        assertThat(d.get(2)).isNull();
    }

    @Test
    @DisplayName("removing from an empty deque returns null")
    public void testRemoveEmpty() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        assertThat(d.removeFirst()).isNull();
        assertThat(d.removeLast()).isNull();
        assertThat(d.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("values stay in order when the front wraps around")
    public void testWrapAround() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        for (int i = 0; i < 5; i++) {
            d.addFirst(i);
        }
        for (int i = 5; i < 8; i++) {
            d.addLast(i);
        }
        assertThat(d.toList()).containsExactly(4, 3, 2, 1, 0, 5, 6, 7).inOrder();
        assertThat(d.removeFirst()).isEqualTo(4);
        assertThat(d.removeLast()).isEqualTo(7);
        d.addFirst(9);
        assertThat(d.toList()).containsExactly(9, 3, 2, 1, 0, 5, 6).inOrder();
    }

    @Test
    @DisplayName("deque survives growing past the initial capacity")
    public void testGrowth() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        for (int i = 0; i < 200; i++) {
            d.addLast(i);
        }
        assertThat(d.size()).isEqualTo(200);
        for (int i = 0; i < 200; i++) {
            assertThat(d.get(i)).isEqualTo(i);
        }
        assertThat(d.get(200)).isNull();
    }

    @Test
    @DisplayName("deque is usable again after removing everything")
    public void testClearThenReuse() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        for (int round = 0; round < 3; round++) {
            for (int i = 0; i < 50; i++) {
                d.addLast(i);
            }
            for (int i = 0; i < 50; i++) {
                assertThat(d.removeFirst()).isEqualTo(i);
            }
            assertThat(d.isEmpty()).isTrue();
        }
    }

    @Test
    @DisplayName("iterator walks the deque in order")
    public void testIterator() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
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
        ArrayDeque61B<Integer> a = new ArrayDeque61B<>();
        ArrayDeque61B<Integer> b = new ArrayDeque61B<>();
        a.addLast(1);
        a.addLast(2);
        b.addFirst(2);
        b.addFirst(1);
        assertThat(a).isEqualTo(b);
        assertThat(a.toString()).isEqualTo("[1, 2]");
    }

    @Test
    @DisplayName("random operations match ArrayList")
    public void testRandomAgainstArrayList() {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        List<Integer> ref = new ArrayList<>();
        Random r = new Random(4321);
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
}
