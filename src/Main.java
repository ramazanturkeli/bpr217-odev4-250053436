import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import siralama.BolumVeSaateGoreKarsilastirici;
import siralama.SaateGoreKarsilastirici;
import yapi.Yardimci;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 4 | Ramazan Faruk Türkeli | 250053436");

        for (Bolum bolum : Bolum.values()) {
            System.out.println(bolum + " -> Muayene süresi: " + bolum.getMuayeneDakikasi() + " dk");
        }

        Poliklinik poliklinik = new Poliklinik();

        Hasta hasta1 = new Hasta(100412, "Mertcan Özdemir", 1996);
        Hasta hasta2 = new Hasta(100415, "Büşra Aydın", 2001);
        Hasta hasta3 = new Hasta(100419, "Kaan Polat", 1991);
        Hasta hasta4 = new Hasta(100423, "Selin Koç", 1998);
        Hasta hasta5 = new Hasta(100428, "Burak Yıldız", 1993);
        Hasta hasta6 = new Hasta(100434, "İrem Güneş", 2003);

        poliklinik.hastaKaydet(hasta1);
        poliklinik.hastaKaydet(hasta2);
        poliklinik.hastaKaydet(hasta3);
        poliklinik.hastaKaydet(hasta4);
        poliklinik.hastaKaydet(hasta5);
        poliklinik.hastaKaydet(hasta6);

        Hasta ayniNumaraliHasta = new Hasta(100412, "Mertcan Özdemir Kayıt", 1996);
        boolean kayitSonucu = poliklinik.hastaKaydet(ayniNumaraliHasta);
        System.out.println("Aynı hasta no kayıt sonucu: " + kayitSonucu + " | Kayıtlı hasta sayısı: " + poliklinik.getKayitliHastalar().size());

        poliklinik.randevuOlustur(hasta1, Bolum.DAHILIYE, "09:15");
        poliklinik.randevuOlustur(hasta2, Bolum.DAHILIYE, "09:00");
        poliklinik.randevuOlustur(hasta3, Bolum.DAHILIYE, "09:45");
        poliklinik.randevuOlustur(hasta4, Bolum.GOZ, "10:10");
        poliklinik.randevuOlustur(hasta5, Bolum.GOZ, "09:30");
        poliklinik.randevuOlustur(hasta6, Bolum.GOZ, "10:45");
        poliklinik.randevuOlustur(hasta2, Bolum.ORTOPEDI, "11:00");
        poliklinik.randevuOlustur(hasta4, Bolum.ORTOPEDI, "08:45");
        poliklinik.randevuOlustur(hasta1, Bolum.KBB, "13:20");
        poliklinik.randevuOlustur(hasta5, Bolum.KBB, "10:00");

        Hasta kayitsizHasta = new Hasta(900111, "Hakan Taş", 1989);
        try {
            poliklinik.randevuOlustur(kayitsizHasta, Bolum.DAHILIYE, "12:00");
        } catch (IllegalArgumentException hata) {
            System.out.println("Beklenen hata (kayıtsız hasta): " + hata.getMessage());
        }

        durumBilgileriniYazdir(poliklinik);

        Randevu ilkCagrilan = poliklinik.siradakiniCagir(Bolum.DAHILIYE);
        Randevu ikinciCagrilan = poliklinik.siradakiniCagir(Bolum.GOZ);

        if (ilkCagrilan != null) {
            ilkCagrilan.durumGuncelle(RandevuDurumu.TAMAMLANDI);
            try {
                ilkCagrilan.durumGuncelle(RandevuDurumu.GELMEDI);
            } catch (IllegalStateException hata) {
                System.out.println("Beklenen hata (kapanmış randevu): " + hata.getMessage());
            }
        }

        if (ikinciCagrilan != null) {
            ikinciCagrilan.durumGuncelle(RandevuDurumu.GELMEDI);
        }

        durumBilgileriniYazdir(poliklinik);

        System.out.println("--- Saate Göre Sıralı Randevular ---");
        poliklinik.randevulariSiraliYazdir(new SaateGoreKarsilastirici());

        System.out.println("--- Bölüm ve Saate Göre Sıralı Randevular ---");
        poliklinik.randevulariSiraliYazdir(new BolumVeSaateGoreKarsilastirici());

        List<Hasta> hastaListesi = new ArrayList<>(poliklinik.getKayitliHastalar());
        Yardimci.listeyiYazdir("--- Hasta Listesi ---", hastaListesi);
        Yardimci.listeyiYazdir("--- Randevu Listesi ---", poliklinik.getRandevular());
    }

    private static void durumBilgileriniYazdir(Poliklinik poliklinik) {
        Map<Bolum, Integer> bekleyenSayilari = poliklinik.bolumBazindaBekleyenSayisi();
        for (Bolum bolum : Bolum.values()) {
            int bekleyen = bekleyenSayilari.get(bolum);
            int tahminiSure = poliklinik.tahminiBeklemeDakikasi(bolum);
            System.out.println(bolum + " -> Bekleyen: " + bekleyen + ", Tahmini bekleme: " + tahminiSure + " dk");
        }
        System.out.println("En kalabalık bölüm: " + poliklinik.enKalabalikBolum());
    }
}