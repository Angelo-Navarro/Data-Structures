public class DS7_Sorts {
    public static void selectionSort(int[] list){
        for (int x = 0; x < list.length; x++){
            int minIndex = x;
            for (int y = x+1; y < list.length; y++){
                if (list[y] < list[minIndex])
                    minIndex = y;
            }
            int placeHold = minIndex;
            minIndex = x;
            x = placeHold;
        }
    }
    public static void insertionSort(int[] list){
        for (int i = 1; i < list.length; i++){
            int temp = list[i];
            int j = i;
            while (j > 0 && list[j-1] > temp){
                list[j] = list[j-1];
                j = j-1;
            }
            list[j] = temp;
        }
    }
    public static void mergeSort (int[] data, int from, int to){

    }
    public static void quickSort(int[] data, int from, int to){
        if (from >= to){
            return;
        }
        int p = (from+to)/2;
        int i = from;
        int j = to;
        while (i <= j){
            if (data[i] <= data[p])
                i++;
            else if (data[i] >= data[p])
                j--;
            else{
                int placeHold = i;
                i = j;
                j = placeHold;
                i++;
                j--;
            }
        }
        if (p < j){
            int george = j;
            j = p;
            p = george;
            p = j;
        }
        else if (p > i){
            int harold = i;
            i = p;
            p = harold;
            p = i;
        }
        quickSort(data, from, p-1);
        quickSort(data, p+1, to);
    }
    public static void heapSort (int[] data){
        DS7_MinHeap heap = new DS7_MinHeap<>();
        for (int i = 0; i < data.length; i++){
            heap.insert(data[i]);
        }
        for (int j = 0; j < data.length; j++){
            data[j] = (int)heap.remove();
        }
    }
}
