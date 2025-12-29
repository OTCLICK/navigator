import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyBag<T> implements MyBagInterface<T>, Iterable<T> {

    private MyNode<T> head;
    private int size;

    public MyBag() {
        this.head = null;
        this.size = 0;
    }

    @Override
    public void add(T item) {
        MyNode<T> newNode = new MyNode<>(item);
        newNode.next = head;
        head = newNode;
        size++;
    }

    @Override
    public boolean contains(T item) {
        for (T currentItem : this) {
            if (currentItem.equals(item)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private MyNode<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T item = current.item;
                current = current.next;
                return item;
            }
        };
    }

}
