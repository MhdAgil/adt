public class mergeSort{
    public static void main(String[] args){

        int[] arr = {22,33,11,21,13,53,23};
        System.out.println("sebelum");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("sesudah");

        mergeSort(arr,0,arr.length - 1);

        for(int j = 0; j<arr.length;j++){
            System.out.print(arr[j] + " ");
        }
    

    }
        /* 

        buat method merge sort dengan parameter array, left, dan right(untuk rekursi)
        buat method merge dengan input parameter array, left, mid, dan right(method untuk membandingkan dan menggabungkan array yang sudah terurut)
        mid = ambil nilai tengah dari left+right
            rekursi mergesort dari left ke mid
            rekursi mergesort dari mid+1 ke right
            merge untuk gabungkan array menggunakan method merge

            //bagian merge
         first of all buat ukutan buat array kiri dan kanan, kiri itu tengah - kiri + 1 dan kanan itu kanan kuragn tengah
         terus buat array kiri kanan seukuran n1 dan n2 yang ukurannya dibuat tadi
         lepastu buat loop buat isi array kiri dan kanan, kalo kiri left + i, kalo kanan mid + j + 1
         buat pointer i dan j = 0, k = kiri

         selama i dan j < n1 and n2
        bandingkan array L[i] dengan R[j], selama dua duanya masih lebih kecil dari n1 dan n2, bandingkan L dengan r..
        kalo L-i lebih kecil masukan ke arr ke k dan i++, berlaku sebaliknya
        //buat array yang masih tersisa di bagian L atau R buat while loop masing masing
        */

    public static void mergeSort(int[] arr, int left, int right){
        //base case
        if(left<right){
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr,mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left,int mid, int right){
        /* first of all buat ukutan buat array kiri dan kanan, kiri itu tengah - kiri + 1 dan kanan itu kanan kuragn tengah
         terus buat array kiri kanan seukuran n1 dan n2 yang ukurannya dibuat tadi
         lepastu buat loop buat isi array kiri dan kanan, kalo kiri left + i, kalo kanan mid + j + 1
         buat pointer i dan j = 0, k = kiri

         selama i dan j < n1 and n2
        bandingkan array L[i] dengan R[j], selama dua duanya masih lebih kecil dari n1 dan n2, bandingkan L dengan r..
        kalo L-i lebih kecil masukan ke arr ke k dan i++, berlaku sebaliknya
        //buat array yang masih tersisa di bagian L atau R buat while loop masing masing
         */
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i = 0 ; i<n1; i++){
            L[i] = arr[left + i];
        }

        for(int j = 0; j<n2 ; j++){
            R[j] = arr[mid + j + 1];
        }


        int i = 0 , j = 0 , k = left;

        while(i<n1 && j<n2){
            if(L[i] < R[j]){
                arr[k] = L[i];
                i++;
            } else{
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while(i<n1){
            arr[k] = L[i];
            i++;
            k++;
        }

        while(j<n2){
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}