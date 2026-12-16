package model;

import java.util.Objects;

public class Hasta {
    private final int hastaNo;
    private final String adSoyad;
    private final int dogumYili;

    public Hasta(int hastaNo, String adSoyad, int dogumYili) {
        if (hastaNo < 100000 || hastaNo > 999999) {
            throw new IllegalArgumentException("Hasta numarası 100000-999999 aralığında olmalıdır.");
        }
        if (adSoyad == null || adSoyad.trim().isEmpty()) {
            throw new IllegalArgumentException("Ad soyad boş olamaz.");
        }
        if (dogumYili < 1900 || dogumYili > 2026) {
            throw new IllegalArgumentException("Doğum yılı 1900-2026 aralığında olmalıdır.");
        }
        this.hastaNo = hastaNo;
        this.adSoyad = adSoyad.trim();
        this.dogumYili = dogumYili;
    }

    public int getHastaNo() {
        return hastaNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public int getDogumYili() {
        return dogumYili;
    }

    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) {
            return true;
        }
        if (!(nesne instanceof Hasta)) {
            return false;
        }
        Hasta diger = (Hasta) nesne;
        return hastaNo == diger.hastaNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hastaNo);
    }

    @Override
    public String toString() {
        return hastaNo + " - " + adSoyad + " (" + dogumYili + ")";
    }
}