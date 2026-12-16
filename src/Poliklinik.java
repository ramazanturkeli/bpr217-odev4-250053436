import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

public class Poliklinik {
    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        if (hasta == null) {
            throw new IllegalArgumentException("Hasta boş olamaz.");
        }
        return kayitliHastalar.add(hasta);
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (!kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException("Hasta kayıtlı değil.");
        }
        Randevu yeniRandevu = new Randevu(hasta, bolum, saat);
        randevular.add(yeniRandevu);

        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<Randevu>());
        }
        bekleyenler.get(bolum).ekle(yeniRandevu);
        return yeniRandevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
        if (kuyruk == null || kuyruk.bosMu()) {
            System.out.println(bolum + " bölümünde bekleyen hasta yok.");
            return null;
        }
        Randevu siradaki = kuyruk.siradakiniAl();
        siradaki.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println(bolum + " - Çağrılan hasta: " + siradaki.getHasta().getAdSoyad());
        return siradaki;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sonuc = new HashMap<>();
        for (Bolum bolum : Bolum.values()) {
            Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
            if (kuyruk == null) {
                sonuc.put(bolum, 0);
            } else {
                sonuc.put(bolum, kuyruk.boyut());
            }
        }
        return sonuc;
    }

    public Bolum enKalabalikBolum() {
        Bolum secilenBolum = null;
        int enFazlaBekleyen = 0;
        for (Bolum bolum : Bolum.values()) {
            Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
            int bekleyenSayisi = (kuyruk == null) ? 0 : kuyruk.boyut();
            if (bekleyenSayisi > enFazlaBekleyen) {
                enFazlaBekleyen = bekleyenSayisi;
                secilenBolum = bolum;
            }
        }
        return secilenBolum;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        Kuyruk<Randevu> kuyruk = bekleyenler.get(bolum);
        if (kuyruk == null) {
            return 0;
        }
        return kuyruk.boyut() * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> kopyaListe = new ArrayList<>(randevular);
        kopyaListe.sort(karsilastirici);
        for (Randevu randevu : kopyaListe) {
            System.out.println(randevu);
        }
    }

    public List<Randevu> getRandevular() {
        return new ArrayList<>(randevular);
    }

    public Set<Hasta> getKayitliHastalar() {
        return new HashSet<>(kayitliHastalar);
    }
}