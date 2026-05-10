public class quickSort {
    public static void main(String[] args) {



        int[] arr = {19,21,11,53,12,13,65,52};

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        quicksort(arr, 0, arr.length-1);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
        }
    }
     
    public static void quicksort( int[] arr, int low, int high){
        if(low<high){
            int pivot  = partition(arr, low, high);
            quicksort(arr, low, pivot - 1 );
            quicksort(arr, pivot+1, high);
        }
    }

    public static int partition(int[] arr, int low, int high){
        /*
        dimulai dengan pivot(biasanya array dengan index terakhir(high)
        lalu buat pointer yang tempatnya diisi oleh array yang sudah diurutkan, dimulai dari luar(low - 1)
        buat perulangan dari low ke high
        perulangan mengecek jika salah satu index lebih kecil daripada pivot maka letakkan di sebelah kiri
        (increment nilai i lalu letakkan array index ke j ke posisi i)

        diluar looping letakkan pivot(arr[high] ke posisi di sebelah i karena i kebawah adalah nilai yang lebih kecil daripada pivot

        return indexnya pivot(sebelah kanan i)

 */


    int pivot = arr[high];
    int i = low - 1;

    for (int j = low; j < high; j++) {
        if(arr[j]<arr[high]){
            i++;
            //swap
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    //swap posisi pivot ke sebleah kaanan i
    int temp = arr[high];
    arr[high] = arr[i+1];
    arr[i+1] = temp;

    return i + 1;

    }
}