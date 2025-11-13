/* 
 * generic indexed priority queue with fixed capacity
*/

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public class IndexedMinPQ<T extends Comparable<T>> implements Iterable<T> {
    
    private T[] pq;
    private Map<T, Integer> id;
    private int n;
    private Comparator<T> comparator;


    public IndexedMinPQ(Class<T> typeClass, int size) {
        this(typeClass, size, Comparator.naturalOrder());            
    }

    @SuppressWarnings("unchecked")
    public IndexedMinPQ(Class<T> typeClass, int size, Comparator<T> comparator) {
        this.comparator = comparator;
        this.pq = (T[]) Array.newInstance(typeClass, size + 2);
        this.id = new HashMap<>();
        this.n = 0;
    }    

    public int size() {
        return this.n;
    }

    private boolean isFull() {
        return this.n == this.pq.length - 1;
    }

    public boolean isEmpty() {
        return this.n == 0;
    }

    public boolean contains(T i) {
        return this.id.containsKey(i);
    }

    public void add(T i) {
        if (contains(i)) {
            update(i);
            return;
        }
        this.pq[++this.n] = i;
        this.id.put(i, this.n);
        swim(this.n);
        if (isFull()) delMin();
    }

    public void update(T i) {
        if (!contains(i)) {
            add(i);
            return;
        }
        swim(this.id.get(i));
        sink(this.id.get(i));
    }

    public T delMin() {
        if (isEmpty()) throw new NoSuchElementException();

        T min = this.pq[1];
        swap(1, this.n);
        this.pq[this.n--] = null;
        sink(1);
        this.id.remove(min);
        return min;
    }

    public T peek() {
        if (isEmpty()) throw new NoSuchElementException();
        return this.pq[1];
    }

    public T remove(T i) {
        if (!contains(i)) throw new NoSuchElementException();

        int index = this.id.get(i);
        swap(index, this.n);
        this.pq[this.n--] = null;
        sink(index);
        this.id.remove(i);
        return i;
    }

    public Iterator<T> iterator() {
        return new pqIterator();
    }

    private class pqIterator implements Iterator<T> {
        private int next = 0;
        public boolean hasNext() {
            return next < n;
        }
        public T next() {
            return pq[++next];
        }
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    @Override
    public String toString() {
        return Arrays.toString(this.pq);
    }

    private void swim(int k) {        
        while (k > 1 && less(k, k / 2)) {
            swap(k, k / 2);
            k /= 2;
        }
    }

    private void sink(int k) {        
        while (k * 2 <= this.n) {
            int c = k * 2;
            if (c < this.n && !less(c, c + 1)) c++;
            if (less(k, c)) break;
            swap(k, c);
            k = c;
        }
    }

    private boolean less(int i, int j) {
        return this.comparator.compare(this.pq[i], this.pq[j]) < 0;
    }

    private void swap(int i, int j) {
        T temp = this.pq[i];
        this.pq[i] = this.pq[j];
        this.pq[j] = temp;
        this.id.put(this.pq[i], i);
        this.id.put(this.pq[j], j);
    }

    public static void main(String[] args) {
        Integer[] test = {2, 6, 5, 3, 5, 8, 9, 7, 9, 3, 2, 3, 8, 4, 6, 2, 6, 4, 3, 3};
        IndexedMinPQ<Integer> pq = new IndexedMinPQ<>(Integer.class, 5);

        // testing add(), peek(), automatic removal of min when full
        for (int i = 0; i < test.length; i++) {
            pq.add(test[i]);
            System.out.println(pq.toString() + ", min: " + pq.peek());
        }

        // testing iterator
        for (int i : pq) {
            System.out.println(i);
        }

        // testing remove()
        for (int i = 0; i < test.length; i++) {
            if (!pq.contains(test[i])) continue;
            int rmv = pq.remove(test[i]);
            System.out.println(pq.toString() + ", rmv: " + rmv + ", test[i]: " + test[i]);
        }
    }
}
