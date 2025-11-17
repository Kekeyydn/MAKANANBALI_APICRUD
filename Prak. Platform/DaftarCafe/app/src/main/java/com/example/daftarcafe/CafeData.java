package com.example.daftarcafe;
import java.util.ArrayList;

public class CafeData {

    private static String[] cafeNames = {
            "Kopi Nako Cinere", "Titik Temu Fatmawati", "Kopium Coffee", "Animo Bread & Coffee",
            "M Bloc Market Café", "Kopikalyan Jakarta", "One Fifteenth Coffee", "Crematology", "Trafique Coffee"
    };

    private static String[] cafeLocations = {
            "Jl. Cinere Raya No.1, Depok", "Jl. Fatmawati Raya No.15, Jakarta Selatan",
            "Jl. Cinere Raya No.123, Depok",
            "Jl. Cipete Raya No.7C, Jakarta Selatan", "Jl. Panglima Polim No.37, Jakarta Selatan",
            "Jl. Wijaya IX No.21, Jakarta Selatan", "Jl. Gandaria I No.63, Jakarta Selatan",
            "Jl. Suryo No.25, Senopati", "Jl. Hang Tuah Raya No.9, Jakarta Selatan"
    };

    private static String[] cafeDescriptions = {
            "Tempat nongkrong hits dengan konsep industrial dan menu kopi khas Nusantara.",
            "Café minimalis dengan suasana adem dan kopi roasted house blend.",
            "Café kekinian dengan area outdoor luas cocok buat kerja santai.",
            "Bakery-café legendaris dengan roti fresh dan espresso nikmat.",
            "Kopi dan brunch spot modern di area M Bloc yang penuh seni.",
            "Café elegan dengan beans pilihan dan desain interior modern.",
            "Café specialty dengan cita rasa kopi berkualitas tinggi.",
            "Café premium dengan nuansa homey dan menu kopi creamy.",
            "Café aesthetic dengan suasana terang dan ambience cozy untuk work from café."
    };

    private static String[] cafePriceRanges = {
            "Rp20.000 - Rp60.000", "Rp25.000 - Rp70.000", "Rp20.000 - Rp55.000",
            "Rp15.000 - Rp45.000", "Rp30.000 - Rp80.000",
            "Rp25.000 - Rp70.000", "Rp35.000 - Rp90.000", "Rp30.000 - Rp75.000", "Rp25.000 - Rp65.000"
    };

    private static int[] cafeImages = {
            R.drawable.kopi_nako, R.drawable.titik_temu, R.drawable.kopium,
            R.drawable.animo, R.drawable.mbloc,
            R.drawable.kopi_kalyan, R.drawable.onefifteenth, R.drawable.crematology, R.drawable.trafique
    };

    static ArrayList<Cafe> getListData() {
        ArrayList<Cafe> list = new ArrayList<>();
        for (int i = 0; i < cafeNames.length; i++) {
            Cafe cafe = new Cafe();
            cafe.setName(cafeNames[i]);
            cafe.setLocation(cafeLocations[i]);
            cafe.setDescription(cafeDescriptions[i]);
            cafe.setPriceRange(cafePriceRanges[i]);
            cafe.setPhoto(cafeImages[i]);
            list.add(cafe);
        }
        return list;
    }
}
