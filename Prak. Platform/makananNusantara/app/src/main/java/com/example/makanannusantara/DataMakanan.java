package com.example.makanannusantara;

import java.util.ArrayList;

public class DataMakanan {
    private static String[] namaMakanan = {
            "Gudeg", "Sate Klathak", "Rendang", "Soto Padang",
            "Pempek", "Tekwan", "Rawon", "Soto Lamongan",
            "Ayam Betutu", "Lawar Bali", "Papeda", "Ikan Kuah Kuning",
            "Coto Makassar", "Konro", "Bubur Manado"
    };

    private static String[] provinsi = {
            "DI Yogyakarta", "DI Yogyakarta", "Sumatera Barat", "Sumatera Barat",
            "Sumatera Selatan", "Sumatera Selatan", "Jawa Timur", "Jawa Timur",
            "Bali", "Bali", "Papua", "Papua", "Sulawesi Selatan", "Sulawesi Selatan", "Sulawesi Utara"
    };

    private static String[] daerah = {
            "Kota Yogyakarta", "Bantul", "Padang", "Padang Panjang",
            "Palembang", "Palembang", "Surabaya", "Lamongan",
            "Gianyar", "Denpasar", "Jayapura", "Manokwari",
            "Makassar", "Gowa", "Manado"
    };

    private static String[] detailMakanan = {
            "Gudeg terbuat dari nangka muda dimasak lama dengan santan, disajikan dengan ayam dan telur, biasanya untuk sarapan.",
            "Sate Klathak berbahan dasar daging kambing muda dibakar dengan tusuk besi, khas Bantul.",
            "Rendang adalah masakan daging sapi dimasak dengan santan dan rempah-rempah, sering disajikan pada upacara adat.",
            "Soto Padang menggunakan daging sapi goreng renyah dengan kuah bening gurih.",
            "Pempek terbuat dari ikan dan sagu, disajikan dengan cuko asam manis pedas.",
            "Tekwan adalah bakso ikan kecil dalam kuah kaldu udang dengan jamur dan soun.",
            "Rawon merupakan sup daging sapi berkuah hitam dari kluwek khas Jawa Timur.",
            "Soto Lamongan memiliki kuah kuning gurih dengan koya, ayam suwir, dan telur.",
            "Ayam Betutu adalah ayam utuh dibumbui rempah khas Bali dan dikukus lama.",
            "Lawar adalah campuran sayur dan daging cincang dibumbui kelapa parut dan rempah khas Bali.",
            "Papeda adalah bubur sagu khas Papua yang disajikan dengan ikan kuah kuning.",
            "Ikan Kuah Kuning berbahan dasar ikan tongkol dengan kuah kunyit dan jeruk nipis.",
            "Coto Makassar terbuat dari jeroan sapi dimasak dengan rempah dan kacang tanah.",
            "Konro adalah sup iga sapi dengan kuah coklat pekat dari rempah khas Makassar.",
            "Bubur Manado berisi jagung, labu, sayur, dan daun kemangi, cocok untuk sarapan."
    };

    private static int[] gambarMakanan = {
            R.drawable.gudeg,
            R.drawable.sate_klathak,
            R.drawable.rendang,
            R.drawable.soto_padang,
            R.drawable.pempek,
            R.drawable.tekwan,
            R.drawable.rawon,
            R.drawable.soto_lamongan,
            R.drawable.ayam_betutu,
            R.drawable.lawar_bali,
            R.drawable.papeda,
            R.drawable.ikan_kuah_kuning,
            R.drawable.coto_makassar,
            R.drawable.konro,
            R.drawable.bubur_manado
    };

    public static ArrayList<Makanan> getListData() {
        ArrayList<Makanan> list = new ArrayList<>();
        for (int i = 0; i < namaMakanan.length; i++) {
            Makanan makanan = new Makanan();
            makanan.setName(namaMakanan[i]);
            makanan.setProvinsi(provinsi[i]);
            makanan.setDaerah(daerah[i]);
            makanan.setDetail(detailMakanan[i]);
            makanan.setPhoto(gambarMakanan[i]);
            list.add(makanan);
        }
        return list;
    }
}
