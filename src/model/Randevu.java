package model;

public class Randevu {
    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null) {
            throw new IllegalArgumentException("Hasta boş olamaz.");
        }
        if (bolum == null) {
            throw new IllegalArgumentException("Bölüm boş olamaz.");
        }
        if (!saatUygunMu(saat)) {
            throw new IllegalArgumentException("Saat HH:MM formatında olmalıdır.");
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    private boolean saatUygunMu(String saatMetni) {
        if (saatMetni == null || saatMetni.length() != 5 || saatMetni.charAt(2) != ':') {
            return false;
        }
        String saatBolumu = saatMetni.substring(0, 2);
        String dakikaBolumu = saatMetni.substring(3, 5);
        for (int i = 0; i < 2; i++) {
            if (!Character.isDigit(saatBolumu.charAt(i)) || !Character.isDigit(dakikaBolumu.charAt(i))) {
                return false;
            }
        }
        int saatDegeri = Integer.parseInt(saatBolumu);
        int dakikaDegeri = Integer.parseInt(dakikaBolumu);
        return saatDegeri >= 0 && saatDegeri <= 23 && dakikaDegeri >= 0 && dakikaDegeri <= 59;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (yeniDurum == null) {
            throw new IllegalArgumentException("Yeni durum boş olamaz.");
        }
        if (this.durum.kapandiMi()) {
            throw new IllegalStateException("Kapanmış randevunun durumu değiştirilemez.");
        }
        this.durum = yeniDurum;
    }

    @Override
    public String toString() {
        return "[" + saat + "] " + bolum + " - " + hasta.getAdSoyad() + " (" + durum + ")";
    }
}