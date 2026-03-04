package ca.ucalgary.cpsc331.a1;

public class MinHeap implements PriorityQueue {

    private int[] heap;
    private int size;
    private int max;

    // Constructor
    public MinHeap(int N) {
        this.max = N;
        this.size = 0; //current values in heap

        this.heap = new int[N]; //max capacity N
    }

    //following 3 functions return the indicies of the requested nodes
    private int parentIndex(int i) {
        return (i-1) /2;
    }

    private int leftIndex(int i) {
        return 2 * i + 1;
    }

    private int rightIndex(int i) {
        return (2*i) +2;
    }

    //swaps two elements at given indicies
    private void swapElements(int i, int j) {
        int placeholder = heap[i];
        heap[i] = heap[j];
        heap[j] = placeholder;
    }

    //fixes heap after root extraction
    private void minHeapify(int i) {
        //only checks internal nodes
        if (i < size/2){
            int newindex = i;

            int left = leftIndex(i);
            int right = rightIndex(i);

            // Make sure right child exists before comparing and gets smaller child
            if (right < size) {
                newindex = (heap[left] < heap[right]) ? left : right;
            } else if (left < size) { // Only left child exists
                newindex = left;
            }

            // Swap if current node is bigger than the smallest child
            if (heap[i] > heap[newindex]) {
                swapElements(i, newindex);
                minHeapify(newindex); // recursive call
            }

        }
    }

    //override functions for priority queue

    //true if heap is empty
    @Override
    public boolean empty() {
        return size == 0;
    }

    //true if heap is full
    @Override
    public boolean full() {
        return size == max;
    }

    //inserts new element into heap
    @Override
    public void insert(int element) {
        if (full()) {
            throw new RuntimeException("ERROR: Heap is at max");
        }

        //plaves element at the end
        heap[size] = element;
        int i = size;
        size += 1;

        //moves the element up to fix the heap
        while (i > 0 && heap[i] < heap[parentIndex(i)]) {
            swapElements(i, parentIndex(i));
            i = parentIndex(i);
        }
    }

    //removes amd returns root
    @Override
    public int extractMin() {
        if (empty()) {
            throw new RuntimeException("ERROR: Heap is empty");
        }
        int min = heap[0];
        heap[0] = heap[size - 1];
        size -= 1;
        minHeapify(0);

        return min;
    }

    //returns root
    @Override
    public int min() {
        if (empty()) {
            throw new RuntimeException("ERROR: Heap is empty.");
        } else {
            return heap[0];
        }
    }


    //to string
    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("size = ").append(size).append("\n");

        int layerLength = 1; //num of elements at layer
        int startIndex = 0;
        while(startIndex < size){
            int endIndex = Math.min(size-1,startIndex+layerLength-1);

            //adds all elements of this layer
            for (int i = startIndex; i <= endIndex;i++){
                string.append(heap[i]);
                if (i < endIndex) {
                    string.append(" ");
                }
            }
            string.append("\n");

            startIndex = endIndex +1;
            layerLength *= 2;
        }

        return string.toString();
    }
}
