import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

public class Lab07 {
    private static Set<Integer> setOf(Integer... xs) {
        Set<Integer> s = new HashMapSet<>();
        for (Integer x : xs) {
            s.add(x);
        }
        return s;
    }

    public static void main(String[] args) {
        Set<Integer> s = setOf(1, 2, 3);
        System.out.println("set: " + s);
        System.out.println("size: " + s.size());
        System.out.println("isEmpty: " + s.isEmpty());
        System.out.println("contains 2: " + s.contains(2));
        System.out.println("add 4: " + s.add(4));
        System.out.println("remove 1: " + s.remove(1));
        System.out.println("set: " + s);
        System.out.println("containsAll [2, 3]: " + s.containsAll(setOf(2, 3)));
        System.out.println("addAll [5, 6]: " + s.addAll(setOf(5, 6)));
        System.out.println("set: " + s);
        System.out.println("removeAll [5, 6]: " + s.removeAll(setOf(5, 6)));
        System.out.println("set: " + s);
        System.out.println("retainAll [2, 3]: " + s.retainAll(setOf(2, 3)));
        System.out.println("set: " + s);
        System.out.println("toArray: " + Arrays.toString(s.toArray()));
        Iterator<Integer> it = s.iterator();
        System.out.print("iterator:");
        while (it.hasNext()) {
            System.out.print(" " + it.next());
        }
        System.out.println();
        s.clear();
        System.out.println("clear: " + s);
        System.out.println("isEmpty: " + s.isEmpty());
    }
}