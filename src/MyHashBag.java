import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyHashBag<T> implements Iterable<T> {
    private static final int INIT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;
    private MyList<MyList<T>> table;
    private int size;

    public MyHashBag() {
        table = new MyList<>();
        for (int i = 0; i < INIT_CAPACITY; i++) {
            table.add(new MyLinkedList<T>());
        }
        size = 0;
    }

    private int hash(T item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        return Math.abs(item.hashCode() % table.size());
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        if ((double) size / table.size() >= LOAD_FACTOR) {
            grow();
        }
        int index = hash(item);
        MyList<T> bucket = table.get(index);
        bucket.add(item);
        size++;
    }


    private void grow() {
        MyList<MyList<T>> oldTable = table;
        table = new MyList<>();
        for (int i = 0; i < oldTable.size() * 2; i++) {
            table.add(new MyLinkedList<T>());
        }
        size = 0;

        for (MyList<T> bucket : oldTable) {
            for (T item : bucket) {
                add(item);
            }
        }
    }

    public boolean contains(T item) {
        if (item == null) {
            return false;
        }
        int index = hash(item);
        return table.get(index).contains(item);
    }

    public int size() {
        return size;
    }

    public void remove(T item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        int index = hash(item);
        MyList<T> bucket = table.get(index);

        if (bucket.contains(item)) {
            bucket.remove(item);
            size--;
        }
    }


    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int bucketIndex = 0;
            private Iterator<T> currentIterator = table.get(0).iterator();

            @Override
            public boolean hasNext() {
                while (bucketIndex < table.size() && !currentIterator.hasNext()) {
                    bucketIndex++;
                    if (bucketIndex < table.size()) {
                        currentIterator = table.get(bucketIndex).iterator();
                    }
                }
                return bucketIndex < table.size() && currentIterator.hasNext();
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return currentIterator.next();
            }
        };
    }

//    public T get(T item) {
//        if (item == null) {
//            throw new IllegalArgumentException();
//        }
//        int index = hash(item);
//        MyList<T> bucket = table.get(index);
//        return bucket.contains(item) ? item : null;
//    }

}
