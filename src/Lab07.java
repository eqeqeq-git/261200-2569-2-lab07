import java.util.Iterator;
import java.util.Set;

public class Lab07 {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean cond) {
        if (cond) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    private static Set<Integer> setOf(Integer... xs) {
        Set<Integer> s = new HashMapSet<>();
        for (Integer x : xs) {
            s.add(x);
        }
        return s;
    }

    public static void main(String[] args) {
        Set<String> s = new HashMapSet<>();
        check("new set is empty", s.isEmpty() && s.size() == 0);
        check("add new element returns true", s.add("hello"));
        check("add another element returns true", s.add("world"));
        check("add duplicate returns false", !s.add("hello"));
        check("size ignores duplicates", s.size() == 2);
        check("contains present element", s.contains("hello"));
        check("contains absent element", !s.contains("nope"));
        check("contains wrong type is false", !s.contains(261200));
        check("remove present returns true", s.remove("hello"));
        check("remove absent returns false", !s.remove("hello"));
        check("remove wrong type has no effect", !s.remove(261200));
        check("size after remove", s.size() == 1);
        check("contains after remove", s.contains("world") && !s.contains("hello"));
        s.clear();
        check("clear empties set", s.isEmpty());

        Set<String> n = new HashMapSet<>();
        check("add null", n.add(null));
        check("contains null", n.contains(null));
        check("add null again", !n.add(null));
        check("remove null", n.remove(null) && n.isEmpty());

        Set<Integer> a = setOf(1, 2, 3, 4);
        check("containsAll subset", a.containsAll(setOf(2, 3)));
        check("containsAll itself", a.containsAll(setOf(1, 2, 3, 4)));
        check("containsAll non-subset", !a.containsAll(setOf(3, 4, 5)));
        check("containsAll empty", a.containsAll(setOf()));

        Set<Integer> u = setOf(1, 2);
        check("addAll with new elements", u.addAll(setOf(2, 3, 4)));
        check("addAll result is union", u.equals(setOf(1, 2, 3, 4)));
        check("addAll with nothing new", !u.addAll(setOf(1, 2)));

        Set<Integer> d = setOf(1, 2, 3, 4);
        check("removeAll changes set", d.removeAll(setOf(3, 4, 5)));
        check("removeAll result is difference", d.equals(setOf(1, 2)));
        check("removeAll with nothing common", !d.removeAll(setOf(7, 8)));

        Set<Integer> r = setOf(1, 2, 3, 4);
        check("retainAll changes set", r.retainAll(setOf(2, 4, 6)));
        check("retainAll result is intersection", r.equals(setOf(2, 4)));
        check("retainAll with nothing to drop", !r.retainAll(setOf(2, 4, 6)));
        check("retainAll with empty clears", r.retainAll(setOf()) && r.isEmpty());

        Set<Integer> it = setOf(10, 20, 30);
        int sum = 0;
        int count = 0;
        for (int x : it) {
            sum += x;
            count++;
        }
        check("iterator visits all elements", sum == 60 && count == 3);

        Iterator<Integer> iter = it.iterator();
        while (iter.hasNext()) {
            if (iter.next() == 20) {
                iter.remove();
            }
        }
        check("iterator remove", it.equals(setOf(10, 30)));

        check("equals same elements", setOf(1, 2, 3).equals(setOf(3, 2, 1)));
        check("equals different elements", !setOf(1, 2, 3).equals(setOf(1, 2)));
        check("hashCode consistent with equals", setOf(1, 2, 3).hashCode() == setOf(3, 2, 1).hashCode());
        check("toArray length", setOf(1, 2, 3).toArray().length == 3);
        check("toArray typed", setOf(1, 2, 3).toArray(new Integer[0]).length == 3);

        Set<Set<Integer>> nested = new HashMapSet<>();
        nested.add(setOf(1, 2));
        check("set of sets contains equal set", nested.contains(setOf(2, 1)));
        check("set of sets rejects equal duplicate", !nested.add(setOf(2, 1)));

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
