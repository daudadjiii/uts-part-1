public class Selection_sort {
    public static void main(String[] args) {

        String[] nama = {"SMA 1","SMA 2","SMA 3","SMA 4","SMK 1","SMK 2","SMK 3","SMK 4","MAN 1","MAN 2"};
        int[] poin = {78,31,22,20,14,54,19,36,13,25};

        // OUTPUT SEBELUM (LITERASI)
        System.out.println("=== DATA SEBELUM DIURUTKAN ===");
        System.out.println("Data berikut merupakan poin sementara dari masing-masing sekolah:");
        for(int i=0; i<poin.length; i++){
            System.out.println(nama[i] + " = " + poin[i]);
        }

        System.out.println("\n==========================================================");

        // PROSES SELECTION SORT
        for(int i=0; i<poin.length-1; i++){
            int minIndex = i;

            for(int j=i+1; j<poin.length; j++){
                if(poin[j] < poin[minIndex]){
                    minIndex = j;
                }
            }

            // Tukar data poin
            int temp = poin[i];
            poin[i] = poin[minIndex];
            poin[minIndex] = temp;

            // Tukar nama biar tetap sesuai
            String tempNama = nama[i];
            nama[i] = nama[minIndex];
            nama[minIndex] = tempNama;

            // Tampilkan iterasi
            System.out.print("Iterasi ke " + (i+1) + " : ");
            tampil(poin);
        }

        // OUTPUT SETELAH
        System.out.println("\n=== DATA SETELAH DIURUTKAN (ASCENDING) ===");
        System.out.println("Data telah diurutkan dari poin terkecil ke terbesar:");
        for(int i=0; i<poin.length; i++){
            System.out.println(nama[i] + " = " + poin[i]);
        }
    }

    // fungsi untuk menampilkan array
    static void tampil(int[] data){
        for(int i=0; i<data.length; i++){
            System.out.print(data[i]);
            if(i < data.length-1){
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}