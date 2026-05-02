public class vectore {

    String[] arr = new String[10];
    int size = 0;

    public void add(String value) {
        arr[size] = value;
        size++;
    }

    public void remove(int index) {
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    public int size() {
        return size;
    }

    public void print() {
        System.out.print("[ ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }
}
