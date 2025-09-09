public class Arraylist {
transient Object[] arr;
private int size;
public Arraylist() {
    arr = new Object[10];
}
public Arraylist(int size) {
    arr = new Object[size];
}
public void add(Object e) {
    if (size == arr.length) {
        Object[] temp = new Object[(int) (size * 1.5)]; // size more 50%
        System.arraycopy(arr, 0, temp, 0, arr.length);
        arr = temp;
    }
    arr[size++] = e;

}
public int size() {
    return size;
}
public Object get(int index) {
    return arr[index];
}

public void remove(int index) {
    if (index < 0 || index >= size) {
        throw new ArrayIndexOutOfBoundsException(index);
    }

    for (int i = index; i < size - 1; i++) {
        arr[i] = arr[i + 1];
    }

    arr[--size] = null;
}
public void clear() {
    for (int i = 0; i < size; i++) {
        arr[i] = null;
    }
    size = 0;
}
public void set(int index, Object e) {
if (index < 0 || index >= size) {
    throw new ArrayIndexOutOfBoundsException(index);
}
arr[index] = e;
}
}
