public class Array1 {
    public static void main(String[] args) {
        String NamaKota []= {"Malang", "Tulungaung" ,"Tuban" ,"Banyuwangi" ,"Jakarta" ,"Surabaya" ,"Blitar"};
        NamaKota[0] = "Malang";
        NamaKota[1] = "Tulungagung";
        NamaKota[2] = "Tuban";
        NamaKota[3] = "Banyuwangi";
        NamaKota[4] = "Jakarta";
        NamaKota[5] = "Surabaya";
        NamaKota[6] = "Blitar";
        System.out.println(NamaKota[0]);

        System.out.println("List Nama Kota");
        for(int i = 0; i < NamaKota.length; i++ ) {
            System.out.println(NamaKota[i]);
        }
    }
}
