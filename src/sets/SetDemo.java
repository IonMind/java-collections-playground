package sets;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.Set;
import java.util.Random;

/**
 * Demonstrates the differences between HashSet, LinkedHashSet, and TreeSet:
 * - HashSet: No guaranteed order, fastest for basic operations
 * - LinkedHashSet: Maintains insertion order
 * - TreeSet: Maintains sorted order, slower due to tree operations
 */
public class SetDemo {

    public static void demonstrateAll() {
        System.out.println("=== SET DEMONSTRATIONS ===\n");

        demonstrateOrdering();
        System.out.println("\n" + "=".repeat(50) + "\n");

        demonstratePerformance(100_000);
        System.out.println("\n" + "=".repeat(50) + "\n");

        demonstrateUniqueElements();
    }

    /**
     * Demonstrates the ordering behavior of each set type
     */
    public static void demonstrateOrdering() {
        System.out.println(">>> ORDERING DEMONSTRATION <<<");

        // Use String values to make HashSet's unpredictable order more obvious
        String[] names = { "Ram", "Sham", "Aman", "Mohit", "Kavita", "Somya", "Chandni", "Atul",
                "Bobby", "Harpal", "Bhupendra", "Nisha", "Muskan", "Simran", "Vani", "Sita",
                "Madan", "Mukul", "Rohit", "Jamshed", "Uma", "Victor", "John", "Subramanyam", "Hari" };

        System.out.println("Inserting 25 names in this order:");
        System.out.println("  " + Arrays.toString(names) + "\n");

        // HashSet - UNPREDICTABLE order (based on hash values, NOT insertion order)
        Set<String> hashSet = new HashSet<>();
        for (String name : names) {
            hashSet.add(name);
        }

        System.out.println("HashSet (UNPREDICTABLE order - depends on hash function):");
        System.out.println("  " + hashSet);
        System.out.println("  ⚠ Order is NOT preserved! Compare with insertion order above.");

        // LinkedHashSet - maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        for (String name : names) {
            linkedHashSet.add(name);
        }

        System.out.println("\nLinkedHashSet (INSERTION order preserved):");
        System.out.println("  " + linkedHashSet);
        System.out.println("  ✓ Same order as inserted!");

        // TreeSet - maintains sorted (alphabetical) order
        Set<String> treeSet = new TreeSet<>();
        for (String name : names) {
            treeSet.add(name);
        }

        System.out.println("\nTreeSet (SORTED alphabetical order):");
        System.out.println("  " + treeSet);
        System.out.println("  ✓ Alphabetically sorted!");
    }

    /**
     * Demonstrates performance differences for add, contains, and iteration
     * operations
     */
    public static void demonstratePerformance(int numElements) {
        System.out.println(">>> PERFORMANCE DEMONSTRATION <<<");
        System.out.println("Testing with " + numElements + " elements\n");

        Random random = new Random(42); // Fixed seed for reproducibility
        Integer[] testData = new Integer[numElements];
        for (int i = 0; i < numElements; i++) {
            testData[i] = random.nextInt(numElements * 2);
        }

        // HashSet Performance
        System.out.println("HashSet:");
        testSetPerformance(new HashSet<>(), testData);

        // LinkedHashSet Performance
        System.out.println("\nLinkedHashSet:");
        testSetPerformance(new LinkedHashSet<>(), testData);

        // TreeSet Performance
        System.out.println("\nTreeSet:");
        testSetPerformance(new TreeSet<>(), testData);
    }

    private static void testSetPerformance(Set<Integer> set, Integer[] testData) {
        // Test add operation
        long startAdd = System.nanoTime();
        for (Integer value : testData) {
            set.add(value);
        }
        long endAdd = System.nanoTime();
        long addTime = (endAdd - startAdd) / 1_000_000;

        // Test contains operation
        Random random = new Random(42);
        long startContains = System.nanoTime();
        int found = 0;
        for (int i = 0; i < testData.length; i++) {
            if (set.contains(random.nextInt(testData.length * 2))) {
                found++;
            }
        }
        long endContains = System.nanoTime();
        long containsTime = (endContains - startContains) / 1_000_000;

        // Test iteration
        long startIteration = System.nanoTime();
        int sum = 0;
        for (Integer value : set) {
            sum += value;
        }
        long endIteration = System.nanoTime();
        long iterationTime = (endIteration - startIteration) / 1_000_000;

        System.out.println("  Add " + testData.length + " elements: " + addTime + " ms");
        System.out
                .println("  Contains " + testData.length + " lookups: " + containsTime);
        System.out.println("  Iterate all " + set.size() + " unique elements: " + iterationTime + " ms");
    }

    /**
     * Demonstrates how sets handle duplicate elements
     */
    public static void demonstrateUniqueElements() {
        System.out.println(">>> UNIQUE ELEMENTS DEMONSTRATION <<<");
        System.out.println("Attempting to add duplicates: 1, 2, 3, 2, 1, 4, 3, 5\n");

        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        Set<Integer> treeSet = new TreeSet<>();

        int[] values = { 1, 2, 3, 2, 1, 4, 3, 5 };

        for (int val : values) {
            hashSet.add(val);
            linkedHashSet.add(val);
            treeSet.add(val);
        }

        System.out.println("HashSet size: " + hashSet.size() + " -> " + hashSet);
        System.out.println("LinkedHashSet size: " + linkedHashSet.size() + " -> " + linkedHashSet);
        System.out.println("TreeSet size: " + treeSet.size() + " -> " + treeSet);
        System.out.println("\nAll sets automatically eliminate duplicates!");
    }

    /**
     * Quick demo with smaller dataset for testing
     */
    public static void quickDemo() {
        System.out.println("=== QUICK SET DEMO ===\n");
        demonstrateOrdering();
        System.out.println("\n" + "=".repeat(50) + "\n");
        demonstratePerformance(10_000);
    }
}
