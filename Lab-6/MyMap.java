
public interface MyMap<K, V> {

    public void clear();

    public boolean containsKey(K key);

    public boolean containsValue(V value);

    public V get(K key);

    public V put(K key, V value);

    public void remove(K key);

    public int size();

    public boolean isEmpty();

    public java.util.Set<Entry<K, V>> entrySet();

    public java.util.Set<K> keySet();

    public java.util.Set<V> values();

    /** Define inner class for Entry */
  public static class Entry<K, V> {
    K key;
    V value;
    
    public Entry(K key, V value) {
      this.key = key;
      this.value = value;
    }
    
    public K getKey() {
      return key;
    }
    
    public V getValue() {
      return value;
    }
    
    @Override
    public String toString() {
      return "[" + key + ", " + value + "]";
    }
  }
}    
