import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.map.Map;
import components.map.Map.Pair;

/**
 * JUnit test fixture for {@code Map<String, String>}'s constructor and kernel
 * methods.
 *
 * @author Angelo Blair
 *
 */
public abstract class MapTest {

    /**
     * Invokes the appropriate {@code Map} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new map
     * @ensures constructorTest = {}
     */
    protected abstract Map<String, String> constructorTest();

    /**
     * Invokes the appropriate {@code Map} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new map
     * @ensures constructorRef = {}
     */
    protected abstract Map<String, String> constructorRef();

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private Map<String, String> createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i])
                    : "" + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private Map<String, String> createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i])
                    : "" + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    // TODO - add test cases for constructor, add, remove, removeAny, value, hasKey, and size
    @Test
    public final void testConstructor() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese");
        Map<String, String> mExpected = this.createFromArgsRef("dog", "corgi", "cat",
                "siamese");

        assertEquals(mExpected, m);
    }

    @Test
    public final void testAddEmpty() {
        Map<String, String> m = this.createFromArgsTest();
        Map<String, String> mExpected = this.createFromArgsRef();

        assertEquals(mExpected, m);
    }

    @Test
    public final void testAddToMap() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese");
        Map<String, String> mExpected = this.createFromArgsRef("dog", "corgi", "cat",
                "siamese", "bird", "parrot");
        m.add("bird", "parrot");

        assertEquals(mExpected, m);
    }

    @Test
    public final void testRemoveFromMap() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese");
        Map<String, String> mExpected = this.createFromArgsRef("dog", "corgi");
        m.remove("cat");
        assertEquals(mExpected, m);
    }

    @Test
    public final void testRemoveToEmpty() {
        Map<String, String> m = this.createFromArgsTest("cat", "siamese");
        Map<String, String> mExpected = this.createFromArgsRef();

        m.remove("cat");
        assertEquals(mExpected, m);
    }

    @Test
    public final void testRemoveAnyToEmptyMap() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi");
        Map<String, String> mExpected = this.createFromArgsRef("dog", "corgi");

        Pair<String, String> item = m.removeAny();
        if (m.hasKey(item.key())) {
            mExpected.remove(item.key());
        }

        assertEquals(mExpected, m);
    }

    @Test
    public final void testRemoveAnyFromMap() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese",
                "bird", "parrot");
        Map<String, String> mExpected = this.createFromArgsRef("dog", "corgi", "cat",
                "siamese", "bird", "parrot");

        Pair<String, String> item = m.removeAny();
        if (m.hasKey(item.key())) {
            mExpected.remove(item.key());
        }

        assertEquals(mExpected, m);

    }

    @Test
    public final void testValue() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese");

        String value = m.value("cat");

        assertEquals("siamese", value);

    }

    @Test
    public final void testHasKeyTrue() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese");

        assertEquals(true, m.hasKey("dog"));
    }

    @Test
    public final void testHasKeyFalse() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese");

        assertEquals(false, m.hasKey("squirrel"));
    }

    @Test
    public final void testSize3() {
        Map<String, String> m = this.createFromArgsTest("dog", "corgi", "cat", "siamese",
                "bird", "parrot");

        assertEquals(3, m.size());
    }

    @Test
    public final void testSizeEmpty() {
        Map<String, String> m = this.createFromArgsTest();

        assertEquals(0, m.size());
    }

}
