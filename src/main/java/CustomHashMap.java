import java.util.ArrayList;
import java.util.List;

public class CustomHashMap<K,V> {
    private static  class Entry<K,V> {
        K key;
        V value;
        Entry<K,V> next;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Entry<K,V>[] buckets;
    private int size;
    private int threshold;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        buckets = new Entry[DEFAULT_CAPACITY];
        size = 0;
        threshold = (int) (DEFAULT_CAPACITY * LOAD_FACTOR);
    }

    @SuppressWarnings("unchecked")
    public CustomHashMap(int initialCapacity) {
        if(initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be more than zero");
        }
        buckets = new Entry[initialCapacity];
        size = 0;
        threshold = (int) (initialCapacity * LOAD_FACTOR);
    }

    private int hash(K key) {
        if(key == null) return 0;
        return key.hashCode() & 0x7FFFFFFF;
    }

    private int getBucketIndex(K key) {
        return hash(key) & buckets.length - 1;
    }

    public V put(K key, V value) {
        if(size >= threshold) resize();

        int index = getBucketIndex(key);
        Entry<K,V> current = buckets[index];

        if(current == null) {
            buckets[index] = new Entry<>(key,value);
            size++;
            return null;
        }

        Entry<K,V> previous = null;
        while (current != null) {
            if(isKeyEqual(current.key, key)){
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            previous = current;
            current = current.next;
        }
        previous.next = new Entry<>(key, value);
        size++;
        return null;
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        Entry<K,V> current = buckets[index];

        while (current != null) {
            if(isKeyEqual(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public V remove(K key) {
        int index = getBucketIndex(key);
        Entry<K,V> current = buckets[index];

        if(current == null) return null;

        if(isKeyEqual(current.key, key)) {
            V oldValue = current.value;
            buckets[index] = current.next;
            size--;
            return oldValue;
        }

        Entry<K,V> previous = current;
        current = current.next;

        while (current != null) {
            if(isKeyEqual(current.key, key)) {
                V oldValue = current.value;
                previous.next = current.next;
                size--;
                return oldValue;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    private boolean isKeyEqual(K key1, K key2) {
        if(key1 == null) {
            return key2 == null;
        }
        return key1.equals(key2);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public List<K> keySet() {
        List<K> keys = new ArrayList<>();
        for(Entry<K,V> bucket : buckets) {
            Entry<K,V> current = bucket;
            while (current != null) {
                keys.add(current.key);
                current = current.next;
            }
        }
        return keys;
    }

    public List<V> values() {
        List<V> values = new ArrayList<>();
        for(Entry<K,V> bucket : buckets) {
            Entry<K,V> current = bucket;
            while (current != null) {
                values.add(current.value);
                current = current.next;
            }
        }
        return values;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K,V>[] oldBuckets = buckets;
        buckets = new Entry[oldBuckets.length * 2];
        size = 0;
        threshold = (int) (buckets.length * LOAD_FACTOR);

        for(Entry<K,V> entry : oldBuckets) {
            Entry<K,V> current = entry;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }
}
