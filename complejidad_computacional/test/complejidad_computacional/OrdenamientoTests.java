package complejidad_computacional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

public class OrdenamientoTests {

    // Map of sorter name -> sorter function (Integer[] specialisation used for most tests)
    private static final Map<String, Consumer<Integer[]>> SORTERS = new LinkedHashMap<>();
    static {
        SORTERS.put("burbujeo", a -> Ordenamiento.burbujeo(a));
        SORTERS.put("insercion", a -> Ordenamiento.insercion(a));
        SORTERS.put("insercionConCentinela", a -> Ordenamiento.insercionConCentinela(a));
        SORTERS.put("seleccion", a -> Ordenamiento.seleccion(a));
        SORTERS.put("qsort (mediana3)", a -> Ordenamiento.qsort(a));
        SORTERS.put("qsortPivotMedio", a -> { if (a.length > 0) Ordenamiento.qsortPivotMedio(a, 0, a.length - 1); });
        SORTERS.put("mergesort", a -> Ordenamiento.mergesort(a));
    }

    // ---------- Helpers ----------
    private static <T extends Comparable<T>> void assertOrdenado(T[] array) {
        for (int i = 1; i < array.length; i++) {
            assertTrue(array[i - 1].compareTo(array[i]) <= 0,
                    "El array no está ordenado en la posición " + (i - 1) + " y " + i);
        }
    }

    private static <T extends Comparable<T>> void assertSortMatchesReference(T[] original, Consumer<T[]> sorter, String sorterName) {
        T[] expected = Arrays.copyOf(original, original.length);
        Arrays.sort(expected);
        T[] copy = Arrays.copyOf(original, original.length);
        sorter.accept(copy);
        assertArrayEquals(expected, copy,
                sorterName + " failed. input: " + Arrays.toString(original) + " expected: " + Arrays.toString(expected) + " got: " + Arrays.toString(copy));
    }

    private static List<Integer[]> permutations(int n) {
        List<Integer[]> res = new ArrayList<>();
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) arr[i] = i;
        permute(arr, 0, res);
        return res;
    }

    private static void permute(Integer[] arr, int l, List<Integer[]> res) {
        if (l == arr.length) {
            res.add(Arrays.copyOf(arr, arr.length));
            return;
        }
        for (int i = l; i < arr.length; i++) {
            swap(arr, l, i);
            permute(arr, l + 1, res);
            swap(arr, l, i);
        }
    }

    private static void swap(Integer[] a, int i, int j) {
        Integer t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    // Casos de prueba comunes
    private static final Integer[] VACIO = {};
    private static final Integer[] UNO = {5};
    private static final Integer[] ORDENADO = {1, 2, 3, 4, 5};
    private static final Integer[] INVERSO = {5, 4, 3, 2, 1};
    private static final Integer[] REPETIDOS = {4, 2, 2, 4, 1, 1, 3};
    private static final Integer[] POS_NEG = {-5, -1, 3, 0, -2, 7, 7};
    private static final String[] STRINGS = {"perro", "gato", "loro", "abeja"};

    // ----------------- BURBUJEO -----------------
    @Test
    @DisplayName("Burbujeo - Casos de borde y generales")
    void testBurbujeo() {
        Integer[] arr1 = Arrays.copyOf(VACIO, VACIO.length);
        Ordenamiento.burbujeo(arr1);
        assertOrdenado(arr1);

        Integer[] arr2 = Arrays.copyOf(UNO, UNO.length);
        Ordenamiento.burbujeo(arr2);
        assertOrdenado(arr2);

        Integer[] arr3 = Arrays.copyOf(ORDENADO, ORDENADO.length);
        Ordenamiento.burbujeo(arr3);
        assertOrdenado(arr3);

        Integer[] arr4 = Arrays.copyOf(INVERSO, INVERSO.length);
        Ordenamiento.burbujeo(arr4);
        assertOrdenado(arr4);

        Integer[] arr5 = Arrays.copyOf(REPETIDOS, REPETIDOS.length);
        Ordenamiento.burbujeo(arr5);
        assertOrdenado(arr5);

        String[] arr6 = Arrays.copyOf(STRINGS, STRINGS.length);
        Ordenamiento.burbujeo(arr6);
        assertOrdenado(arr6);
    }

    // ----------------- INSERCIÓN -----------------
    @Test
    @DisplayName("Inserción - Casos de borde y generales")
    void testInsercion() {
        Integer[] arr1 = Arrays.copyOf(VACIO, VACIO.length);
        Ordenamiento.insercion(arr1);
        assertOrdenado(arr1);

        Integer[] arr2 = Arrays.copyOf(UNO, UNO.length);
        Ordenamiento.insercion(arr2);
        assertOrdenado(arr2);

        Integer[] arr3 = Arrays.copyOf(ORDENADO, ORDENADO.length);
        Ordenamiento.insercion(arr3);
        assertOrdenado(arr3);

        Integer[] arr4 = Arrays.copyOf(INVERSO, INVERSO.length);
        Ordenamiento.insercion(arr4);
        assertOrdenado(arr4);

        Integer[] arr5 = Arrays.copyOf(POS_NEG, POS_NEG.length);
        Ordenamiento.insercion(arr5);
        assertOrdenado(arr5);
    }

    // ----------------- INSERCIÓN CON CENTINELA -----------------
    @Test
    @DisplayName("Inserción con Centinela - Casos de borde y generales")
    void testInsercionConCentinela() {
        Integer[] arr1 = Arrays.copyOf(ORDENADO, ORDENADO.length);
        Ordenamiento.insercionConCentinela(arr1);
        assertOrdenado(arr1);

        Integer[] arr2 = Arrays.copyOf(INVERSO, INVERSO.length);
        Ordenamiento.insercionConCentinela(arr2);
        assertOrdenado(arr2);

        Integer[] arr3 = Arrays.copyOf(REPETIDOS, REPETIDOS.length);
        Ordenamiento.insercionConCentinela(arr3);
        assertOrdenado(arr3);
    }

    // ----------------- SELECCIÓN -----------------
    @Test
    @DisplayName("Selección - Casos de borde y generales")
    void testSeleccion() {
        Integer[] arr1 = Arrays.copyOf(VACIO, VACIO.length);
        Ordenamiento.seleccion(arr1);
        assertOrdenado(arr1);

        Integer[] arr2 = Arrays.copyOf(INVERSO, INVERSO.length);
        Ordenamiento.seleccion(arr2);
        assertOrdenado(arr2);

        Integer[] arr3 = Arrays.copyOf(REPETIDOS, REPETIDOS.length);
        Ordenamiento.seleccion(arr3);
        assertOrdenado(arr3);
    }

    // ----------------- QUICKSORT -----------------
    @Test
    @DisplayName("Quicksort - Casos de borde y generales")
    void testQsort() {
        Integer[] arr1 = Arrays.copyOf(VACIO, VACIO.length);
        Ordenamiento.qsort(arr1);
        assertOrdenado(arr1);

        Integer[] arr2 = Arrays.copyOf(UNO, UNO.length);
        Ordenamiento.qsort(arr2);
        assertOrdenado(arr2);

        Integer[] arr3 = Arrays.copyOf(POS_NEG, POS_NEG.length);
        Ordenamiento.qsort(arr3);
        assertOrdenado(arr3);

        Integer[] arr4 = Arrays.copyOf(REPETIDOS, REPETIDOS.length);
        Ordenamiento.qsort(arr4);
        assertOrdenado(arr4);
    }

    // ----------------- MERGESORT -----------------
    @Test
    @DisplayName("Mergesort - Casos de borde y generales")
    void testMergesort() {
        Integer[] arr1 = Arrays.copyOf(VACIO, VACIO.length);
        Ordenamiento.mergesort(arr1);
        assertOrdenado(arr1);

        Integer[] arr2 = Arrays.copyOf(UNO, UNO.length);
        Ordenamiento.mergesort(arr2);
        assertOrdenado(arr2);

        Integer[] arr3 = Arrays.copyOf(ORDENADO, ORDENADO.length);
        Ordenamiento.mergesort(arr3);
        assertOrdenado(arr3);

        Integer[] arr4 = Arrays.copyOf(INVERSO, INVERSO.length);
        Ordenamiento.mergesort(arr4);
        assertOrdenado(arr4);

        String[] arr5 = Arrays.copyOf(STRINGS, STRINGS.length);
        Ordenamiento.mergesort(arr5);
        assertOrdenado(arr5);
    }

    // ---------- Tests: exhaustive permutations (detect off-by-one & partition bugs) ----------
    @Test
    @DisplayName("Permutations (n <= 6) — detect off-by-one / partition errors")
    void testPermutationsAllSorters() {
        for (int n = 0; n <= 6; n++) {
            List<Integer[]> perms = permutations(n);
            for (Integer[] p : perms) {
                for (Map.Entry<String, Consumer<Integer[]>> entry : SORTERS.entrySet()) {
                    assertSortMatchesReference(p, (Consumer<Integer[]>) entry.getValue(), entry.getKey());
                }
            }
        }
    }

    // ---------- Tests: exhaustive small-alphabet inputs for qsort (find i==j partition issues) ----------
    @Test
    @DisplayName("Quicksort (mediana3) — arrays over small alphabet (length <= 8, values in {0,1,2})")
    void testQsortExhaustiveSmallAlphabet() {
        int[] alphabet = {0, 1, 2};
        for (int len = 0; len <= 8; len++) {
            genAllArraysAndTestQsort(len, alphabet);
        }
    }

    private static void genAllArraysAndTestQsort(int len, int[] alphabet) {
        int[] cur = new int[len];
        genRec(0, cur, alphabet);
    }

    private static void genRec(int idx, int[] cur, int[] alphabet) {
        if (idx == cur.length) {
            Integer[] a = new Integer[cur.length];
            for (int i = 0; i < cur.length; i++) a[i] = cur[i];
            Integer[] expected = Arrays.copyOf(a, a.length);
            Arrays.sort(expected);
            Integer[] copy = Arrays.copyOf(a, a.length);
            Ordenamiento.qsort(copy);
            assertArrayEquals(expected, copy, "qsort failed for input: " + Arrays.toString(a));
            return;
        }
        for (int v : alphabet) {
            cur[idx] = v;
            genRec(idx + 1, cur, alphabet);
        }
    }

    // ---------- Randomized stress for quicksort (lots of duplicates) ----------
    @Test
    @DisplayName("Quicksort (random small-range tests) — detects subtle partition bugs with duplicates")
    void testQsortRandomSmallRange() {
        Random rnd = new Random(1234567);
        for (int t = 0; t < 2000; t++) {
            int n = rnd.nextInt(50);
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(5) - 2;

            Integer[] expected = Arrays.copyOf(a, a.length);
            Arrays.sort(expected);
            Integer[] copy = Arrays.copyOf(a, a.length);
            Ordenamiento.qsort(copy);
            assertArrayEquals(expected, copy, "qsort random failed for input: " + Arrays.toString(a));
        }
    }

    // ---------- Stability tests ----------
    static class Pair implements Comparable<Pair> {
        final int key;
        final int id;

        Pair(int key, int id) {
            this.key = key;
            this.id = id;
        }

        @Override
        public int compareTo(Pair o) {
            return Integer.compare(this.key, o.key);
        }

        @Override
        public String toString() {
            return key + ":" + id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Pair)) return false;
            Pair pair = (Pair) o;
            return key == pair.key && id == pair.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(key, id);
        }
    }

    private static Map<Integer, List<Integer>> groupIds(Pair[] arr) {
        Map<Integer, List<Integer>> map = new LinkedHashMap<>();
        for (Pair p : arr) {
            map.computeIfAbsent(p.key, k -> new ArrayList<>()).add(p.id);
        }
        return map;
    }

    @Test
    @DisplayName("Mergesort is stable (preserves relative order of equal keys)")
    void testMergesortStability() {
        Pair[] arr = new Pair[] {
                new Pair(2, 0), new Pair(1, 1), new Pair(2, 2), new Pair(1, 3), new Pair(2, 4), new Pair(1, 5)
        };
        Pair[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        Pair[] copy = Arrays.copyOf(arr, arr.length);
        Ordenamiento.mergesort(copy);

        assertEquals(groupIds(expected), groupIds(copy), "mergesort is not stable");
    }

    @Test
    @DisplayName("Insertion (regular) is stable")
    void testInsertionStability() {
        Pair[] arr = new Pair[] { new Pair(1,0), new Pair(2,1), new Pair(1,2), new Pair(2,3), new Pair(1,4) };
        Pair[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        Pair[] copy = Arrays.copyOf(arr, arr.length);
        Ordenamiento.insercion(copy);

        assertEquals(groupIds(expected), groupIds(copy), "insercion must be stable");
    }

    @Test
    @DisplayName("Burbujeo (bubble) is stable")
    void testBurbujeoStability() {
        Pair[] arr = new Pair[] { new Pair(1,0), new Pair(1,1), new Pair(1,2), new Pair(1,3) };
        Pair[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        Pair[] copy = Arrays.copyOf(arr, arr.length);
        Ordenamiento.burbujeo(copy);

        assertEquals(groupIds(expected), groupIds(copy), "burbujeo must be stable");
    }

    @Test
    @DisplayName("InsercionConCentinela is stable")
    void testInsercionConCentinelaStability() {
        Pair[] arr = new Pair[] { new Pair(2,0), new Pair(1,1), new Pair(2,2), new Pair(1,3) };
        Pair[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        Pair[] copy = Arrays.copyOf(arr, arr.length);
        Ordenamiento.insercionConCentinela(copy);

        assertEquals(groupIds(expected), groupIds(copy), "insercionConCentinela must be stable");
    }

    // ---------- Misc edge cases ----------

    @Test
    @DisplayName("Mergesort accepts null (no NPE)")
    void testMergesortNullDoesNotThrow() {
        assertDoesNotThrow(() -> Ordenamiento.mergesort(null));
    }

    @Test
    @DisplayName("All-equal arrays")
    void testAllEqualArrays() {
        for (Map.Entry<String, Consumer<Integer[]>> entry : SORTERS.entrySet()) {
            Integer[] a = new Integer[20];
            Arrays.fill(a, 7);
            Integer[] expected = Arrays.copyOf(a, a.length);
            Arrays.sort(expected);
            Integer[] copy = Arrays.copyOf(a, a.length);
            entry.getValue().accept(copy);
            assertArrayEquals(expected, copy, entry.getKey() + " failed on all-equal array");
        }
    }
}
