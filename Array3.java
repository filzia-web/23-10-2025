public class Array3 {
    public static void main(String[] args) {
     String namaHewanPeliharaan[] = {"ikan", "musang","jerapah"};

     for(int i = 0; i < namaHewanPeliharaan.length; i++) {
        if(namaHewanPeliharaan[i].length()>4){
            System.out.println(namaHewanPeliharaan[i]);
        }
     }
    }
}
