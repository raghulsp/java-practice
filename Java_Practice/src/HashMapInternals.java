import java.util.HashMap;

/**
 * Demonstrates how HashMap works internally:
 *
 *  1. hashCode()  → determines which bucket (array index) the key goes into
 *  2. equals()    → resolves collisions: finds the right key within a bucket
 *  3. Collision   → two keys land in the same bucket (same hashCode)
 *  4. Resizing    → when load factor (default 0.75) is exceeded, the array doubles
 */
public class HashMapInternals {

    // ── Custom key so we can control hashCode / equals ──────────────────────
    static class Key {
        String value;
        int fixedHash; // lets us force collisions

        Key(String value, int fixedHash) {
            this.value = value;
            this.fixedHash = fixedHash;
        }

        @Override
        public int hashCode() {
            System.out.println("  hashCode() called for key='" + value
                    + "' → " + fixedHash);
            return fixedHash;
        }

        @Override
        public boolean equals(Object obj) {
            Key other = (Key) obj;
            boolean result = this.value.equals(other.value);
            System.out.println("  equals() called: '" + value
                    + "' vs '" + other.value + "' → " + result);
            return result;
        }

        @Override
        public String toString() { return value; }
    }

    public static void main(String[] args) {

        // ── Step 1: Normal put — each key hashes to a different bucket ───────
        System.out.println("=== Step 1: Normal put (unique hash codes) ===");
        HashMap<Key, String> map = new HashMap<>();

        Key k1 = new Key("Alice", 10);
        Key k2 = new Key("Bob",   20);
        Key k3 = new Key("Carol", 30);

        map.put(k1, "Engineer");
        map.put(k2, "Designer");
        map.put(k3, "Manager");

        System.out.println("Map: " + map + "\n");

        // ── Step 2: get — hashCode narrows to bucket, equals finds the key ───
        System.out.println("=== Step 2: get('Bob') ===");
        Key lookup = new Key("Bob", 20); // same hash + same value → found
        System.out.println("Result: " + map.get(lookup) + "\n");

        // ── Step 3: Collision — two keys share the same bucket ───────────────
        System.out.println("=== Step 3: Collision (same hashCode, different keys) ===");
        HashMap<Key, String> collidingMap = new HashMap<>();

        Key c1 = new Key("Dave",  42); // same hash →
        Key c2 = new Key("Eve",   42); // same bucket, chained as linked list
        Key c3 = new Key("Frank", 42); // same bucket, chained further

        collidingMap.put(c1, "Dev");
        collidingMap.put(c2, "QA");
        collidingMap.put(c3, "Ops");

        System.out.println("Colliding map: " + collidingMap);

        // Retrieving 'Frank' requires walking the chain: equals() called 3 times
        System.out.println("\nLooking up 'Frank' in collision bucket:");
        Key lookupFrank = new Key("Frank", 42);
        System.out.println("Result: " + collidingMap.get(lookupFrank) + "\n");

        // ── Step 4: Duplicate key — same hash AND same equals → value updated ─
        System.out.println("=== Step 4: Duplicate key (same hash + same equals) ===");
        HashMap<Key, String> dupMap = new HashMap<>();
        Key d1 = new Key("Alice", 99);
        Key d2 = new Key("Alice", 99); // logically equal to d1

        dupMap.put(d1, "v1");
        System.out.println("After first put:  " + dupMap);
        dupMap.put(d2, "v2"); // should overwrite
        System.out.println("After second put: " + dupMap + "\n");

        // ── Step 5: Null key — always stored in bucket 0 ─────────────────────
        System.out.println("=== Step 5: Null key ===");
        HashMap<String, String> nullMap = new HashMap<>();
        nullMap.put(null, "nullValue");
        nullMap.put("A",  "aValue");
        System.out.println("Map with null key: " + nullMap);
        System.out.println("Get null key: " + nullMap.get(null) + "\n");

        // ── Step 6: Load factor & resize ─────────────────────────────────────
        System.out.println("=== Step 6: Load factor & resize ===");
        // Default: initial capacity = 16, load factor = 0.75
        // Resize triggers when size > 16 * 0.75 = 12
        HashMap<Integer, Integer> resizeMap = new HashMap<>(4, 0.75f); // tiny map
        System.out.println("Initial capacity=4, load factor=0.75 → resizes at 3 entries");
        for (int i = 1; i <= 6; i++) {
            resizeMap.put(i, i * 10);
            System.out.println("  put(" + i + ") → size=" + resizeMap.size());
        }
        System.out.println("\nKey takeaway: capacity doubles on resize, entries are rehashed");
    }
}
