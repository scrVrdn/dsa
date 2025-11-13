/* 
 * generic segment tree data structure
 */

import java.lang.reflect.Array;

public class MinSegmentTree<T extends Comparable<T>> {
    private final int n;
    private T[] tree;

    @SuppressWarnings("unchecked")
    public MinSegmentTree(T[] originalArray) {
        this.n = originalArray.length;
        this.tree = (T[]) Array.newInstance(originalArray.getClass().getComponentType(), this.n * 2);
        System.arraycopy(originalArray, 0, this.tree, this.n, this.n);

        for (int k = this.n - 1; k > 0; k--) {
            this.tree[k] = lesserOf(this.tree[k * 2], this.tree[k * 2 + 1]);
        }
    }

    // NB: both lo and hi are inclusive
    public T min(int lo, int hi) {
        T min = null;
        lo += this.n;
        hi += this.n;
        while (lo <= hi) {
            if (lo % 2 != 0) {
                min = lesserOf(min, this.tree[lo]);
                lo++;
            }

            if (hi % 2 == 0) {
                min = lesserOf(min, this.tree[hi]);
                hi--;
            }

            lo /= 2;
            hi /= 2;            
        }

        return min;
    }

    public void update(int index, T newValue) {
        int k = this.n + index;
        this.tree[k] = newValue;
        k /= 2;
        while (k > 0) {
            this.tree[k] = lesserOf(this.tree[k * 2], this.tree[k * 2 + 1]);
            k /= 2;
        }
    }

    private T lesserOf(T a, T b) {
        if (a == null) return b;
        if (b == null) return a;
        return a.compareTo(b) < 0 ? a : b;
    }

    public static void main(String[] args) {
        Integer[] test = {2, 6, 5, 3, 5, 8, 9, 7, 9, 3, 2, 3, 8, 4, 6, 2, 6, 4, 3, 3};
        MinSegmentTree<Integer> tree = new MinSegmentTree<>(test);

        int lo = 0;
        for (int hi = lo + 2; hi < test.length; lo++, hi++) {
            if (hi < test.length - 1) System.out.printf("%d, ", tree.min(lo, hi));
            else System.out.println(tree.min(lo, hi));
        }
    }
}
