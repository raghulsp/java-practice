

import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class Experiment {

    public static void main(String[] args) {

        // // int[] charCountInWindow = new int[26];
        // // System.out.println('Z'-'A');


        // // int a = 96;
        // // int b = 13;

        // // int c = 96/14;
        // // System.out.println(c);

        // // Compound assignment x += y vs x = x + y:
        // // Compound includes an implicit cast (can compile where explicit wouldn't, e.g., byte += int).

        // // byte x = 10;
        // // int y = 5;

        // // x += y;              // OK: implicit cast, equivalent to x = (byte)(x + y)
        // // // x = x + y;        // Compile error: int cannot be converted to byte without explicit cast
        // // System.out.println(x);


        // // Multiple catch vs Multi-catch |: Multiple catches handle types separately;
        // // multi-catch (A | B) shares one block.

        // try {
        //     int[] arr = new int[2];
        //     System.out.println(arr[5] / 0);
        // } catch (ArrayIndexOutOfBoundsException e) {
        //     System.out.println("Index problem: " + e.getMessage());
        // } catch (ArithmeticException e) {
        //     System.out.println("Math problem: " + e.getMessage());
        // }

        // try {
        //     int[] arr = new int[2];
        //     System.out.println(arr[5] / 0);
        // } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
        //     // Shared block: e is effectively final and typed as the common supertype
        //     System.out.println("Problem: " + e.getMessage());
        // }

        // // Making a list immutable:
        // // List.of(...) and Collections.unmodifiableList(...) both throw UnsupportedOperationException on mutation.
        // // Difference: List.of rejects nulls and copies the data; unmodifiableList is just a read-only view over the original
        // // (so changes to the backing list still show through).

        // List<String> immutableList = List.of("a", "b", "c");
        // try {
        //     immutableList.add("d");
        // } catch (UnsupportedOperationException e) {
        //     System.out.println("Cannot modify: " + e.getMessage());
        // }

        // List<String> backing = new ArrayList<>(List.of("x", "y"));
        // List<String> view = Collections.unmodifiableList(backing);
        // backing.add("z");
        // System.out.println(view); // [x, y, z] - view reflects changes to the backing list

        // // Fail-fast vs Fail-safe (exception sense):
        // // Fail-fast throws on concurrent modification; fail-safe iterates a copy without throwing.

        // List<String> failFastList = new ArrayList<>(List.of("a", "b", "c"));
        // try {
        //     for (String s : failFastList) {
        //         System.out.println("fail-fast: " + s);
        //         failFastList.add("d"); // structural modification during iteration
        //     }
        // } catch (ConcurrentModificationException e) {
        //     System.out.println("Fail-fast threw: " + e.getClass().getSimpleName());
        // }

        // List<String> failSafeList = new CopyOnWriteArrayList<>(List.of("a", "b", "c"));
        // for (String s : failSafeList) {
        //     System.out.println("fail-safe: " + s);
        //     failSafeList.add("d"); // iterator works off a snapshot, so no exception (and "d" won't be seen here)
        // }
        // System.out.println(failSafeList);

        // // Modifying safely through the iterator itself (not the backing list):
        // // Iterator.remove() and ListIterator.add()/set() update the iterator's own state,
        // // so they don't trigger ConcurrentModificationException.

        // List<String> viaIterator = new ArrayList<>(List.of("a", "b", "c", "d"));
        // ListIterator<String> it = viaIterator.listIterator();
        // while (it.hasNext()) {
        //     String s = it.next();
        //     if (s.equals("b")) {
        //         it.remove();        // safe: removes "b" via the iterator
        //     } else if (s.equals("c")) {
        //         it.set("C");        // safe: replaces "c" with "C"
        //         it.add("c2");       // safe: inserts "c2" right after "C"
        //     }
        // }
        // System.out.println();
        // System.out.println();
        // System.out.println(viaIterator); // [a, C, c2, d]

        // // remove(int index) vs remove(Object) on List<Integer>:
        // // index removes by position; Object removes by value — ambiguity gotcha.

        // List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 40));
        // numbers.remove(1);              // calls remove(int index): removes element AT index 1 -> removes 20 -> [10, 30, 40]
        // System.out.println(numbers);

        // numbers.remove(Integer.valueOf(30)); // calls remove(Object): removes the value 30 -> [10, 40]
        // System.out.println(numbers);

        // // Generics vs Raw types:
        // // Generics give compile-time type safety; raw types lose it (unchecked warnings).

        // List<String> typedList = new ArrayList<>();
        // typedList.add("hello");
        // // typedList.add(42);             // Compile error: int cannot be converted to String
        // String s1 = typedList.get(0);     // no cast needed, type-checked at compile time
        // System.out.println(s1);

        // List rawList = new ArrayList(); // raw type: compiler drops type checking from here on (unchecked warnings below)
        // rawList.add("hello");
        // rawList.add(42);                  // compiles fine: raw type loses type checking (unchecked warning)
        // String s2 = (String) rawList.get(1); // compiles, but throws ClassCastException at runtime (it's an Integer)
        // System.out.println(s2);

        // volatile vs AtomicInteger:
        // volatile gives visibility only; Atomic gives lock-free atomic compound ops (CAS).

        // NOTE: the race needs enough threads/iterations to actually produce overlapping read-modify-write
        // windows on count++. Too few of either and the threads rarely collide, so you may see 2000 from
        // both and wrongly conclude volatile is "fine" - it isn't, it's just that you didn't hit the race.
        int threadCount = 8;
        int iterations = 100_000;

        VolatileCounter volatileCounter = new VolatileCounter();
        AtomicCounter atomicCounter = new AtomicCounter();

        Runnable incrementBoth = () -> {
            for (int i = 0; i < iterations; i++) {
                volatileCounter.increment(); // read-modify-write is NOT atomic, even though the field is volatile
                atomicCounter.increment();   // compound op done atomically via compareAndSet (CAS)
            }
        };

        Thread[] threads = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(incrementBoth);
            threads[i].start();
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        int expected = threadCount * iterations;
        // volatile's count is typically LOWER than expected due to lost updates (race on count++:
        // read, increment, write are three separate steps - another thread can sneak in between them).
        // AtomicInteger is reliably correct because incrementAndGet() is a single atomic CAS-based operation.
        System.out.println("expected: " + expected);
        System.out.println("volatile counter (visibility only, racy ++): " + volatileCounter.get());
        System.out.println("atomic counter (CAS-based, always correct): " + atomicCounter.get());

    }

    static class VolatileCounter {
        private volatile int count = 0;

        void increment() {
            count++; // read, increment, write - three steps, not atomic; volatile only guarantees visibility of each step
        }

        int get() {
            return count;
        }
    }

    static class AtomicCounter {
        private final AtomicInteger count = new AtomicInteger(0);

        void increment() {
            count.incrementAndGet(); // single atomic compound operation backed by CAS, no lost updates
        }

        int get() {
            return count.get();
        }
    }

    

    

}
