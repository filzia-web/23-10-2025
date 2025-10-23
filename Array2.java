public class Array2 {
    public static void main(String[] args) {
        
        String NamaMapel[] = new String[6];
        int NomorUrut[] = {1,2,3,4,5,6};
        NamaMapel[0] = "1. Matematika";
        NamaMapel[1] = "2. Bahasa Indonesia";
        NamaMapel[2] = "3. Bahasa Inggris";
        NamaMapel[3] = "4. IPA";
        NamaMapel[4] = "5. IPS";
        NamaMapel[5] = "6. Agama";

        System.out.println("List nama mapel");
        for(int i = 0; i <  NamaMapel.length; i++) {
                System.out.println(NamaMapel[i]);
            }
        }
    }
        
        
        