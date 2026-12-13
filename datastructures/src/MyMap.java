import java.util.ArrayList;

    public class MyMap<K, V> {

        private ArrayList<K> keys = new ArrayList<>();
        private ArrayList<V> values = new ArrayList<>();

        public boolean isEmpty() {
            return keys.isEmpty();
        }

        public int size() {
            return keys.size();
        }

        public void put(K key, V value) {
            int index = keys.indexOf(key);

            if (index != -1) {
                values.set(index, value);
            } else {
                keys.add(key);
                values.add(value);
            }
        }

        public V get(K key) {
            int index = keys.indexOf(key);

            if (index != -1) {
                return values.get(index);
            }

            return null;
        }

        public boolean containsKey(K key) {
            return keys.contains(key);
        }

        public V remove(K key) {
            int index = keys.indexOf(key);

            if (index != -1) {
                keys.remove(index);
                return values.remove(index);
            }

            return null;
        }

        public void clear() {
            keys.clear();
            values.clear();
        }
    }

