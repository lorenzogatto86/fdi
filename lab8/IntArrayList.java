// Lista dinamica di interi basata su array ridimensionabile,
// arricchita con gli algoritmi di ordinamento Selection Sort, Insertion Sort e Merge Sort.
public class IntArrayList {
    private static final int INITIAL_SIZE = 1;

    private int[] v;
    private int vSize;

    public IntArrayList() {
        v = new int[INITIAL_SIZE];
        vSize = 0;
    }

    // Costruttore da array: crea una copia indipendente degli elementi passati
    public IntArrayList(int[] array) {
        if (array == null || array.length == 0) {
            v = new int[INITIAL_SIZE];
            vSize = 0;
        } else {
            v = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                v[i] = array[i];
            }
            vSize = array.length;
        }
    }

    // Raddoppia la capacita' fisica dell'array interno copiando solo gli elementi validi
    public void resize() {
        int[] newV = new int[v.length * 2];
        for (int i = 0; i < vSize; i++) {
            newV[i] = v[i];
        }
        v = newV;
    }

    public int get(int index) {
        if (index < 0 || index >= vSize) {
            throw new IllegalArgumentException("Indice non valido: " + index);
        }
        return v[index];
    }

    public int size() {
        return vSize;
    }

    public void add(int element) {
        if (vSize == v.length) {
            resize();
        }
        v[vSize] = element;
        vSize++;
    }

    public boolean contains(int element) {
        for (int i = 0; i < vSize; i++) {
            if (v[i] == element) {
                return true;
            }
        }
        return false;
    }

    public void add(int position, int element) {
        if (position < 0 || position > vSize) {
            throw new IllegalArgumentException("Posizione di inserimento non valida: " + position);
        }
        if (vSize == v.length) {
            resize();
        }
        // Sposta a destra gli elementi a partire dalla fine per fare spazio
        for (int i = vSize; i > position; i--) {
            v[i] = v[i - 1];
        }
        v[position] = element;
        vSize++;
    }

    public int remove(int position) {
        if (position < 0 || position >= vSize) {
            throw new IllegalArgumentException("Posizione di rimozione non valida: " + position);
        }
        int removed = v[position];
        for (int i = position; i < vSize - 1; i++) {
            v[i] = v[i + 1];
        }
        vSize--;
        return removed;
    }

    // Selection Sort: a ogni passo cerca il minimo nella parte non ordinata
    // e lo scambia con l'elemento in posizione i. Complessita' O(n^2).
    public void selectionSort() {
        for (int i = 0; i < vSize - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < vSize; j++) {
                if (v[j] < v[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = v[i];
                v[i] = v[minIndex];
                v[minIndex] = temp;
            }
        }
    }

    // Insertion Sort: inserisce ogni elemento nella posizione corretta della parte
    // gia' ordinata a sinistra. O(n^2) nel caso peggiore, O(n) se gia' ordinato.
    public void insertionSort() {
        for (int i = 1; i < vSize; i++) {
            int key = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > key) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = key;
        }
    }

    // Merge Sort: divide ricorsivamente la parte valida [0..vSize-1] e fonde le meta' ordinate.
    // Complessita' O(n log n) in tutti i casi.
    public void mergeSort() {
        if (vSize <= 1) {
            return;
        }
        mergeSortRec(0, vSize - 1);
    }

    private void mergeSortRec(int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortRec(left, mid);
        mergeSortRec(mid + 1, right);
        merge(left, mid, right);
    }

    // Fonde due sotto-array contigui gia' ordinati: v[left..mid] e v[mid+1..right]
    private void merge(int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (v[i] <= v[j]) {
                temp[k++] = v[i++];
            } else {
                temp[k++] = v[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = v[i++];
        }
        while (j <= right) {
            temp[k++] = v[j++];
        }

        for (int idx = 0; idx < temp.length; idx++) {
            v[left + idx] = temp[idx];
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < vSize; i++) {
            sb.append(v[i]);
            if (i < vSize - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
