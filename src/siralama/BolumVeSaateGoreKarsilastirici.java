package siralama;

import java.util.Comparator;
import model.Randevu;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu ilkRandevu, Randevu ikinciRandevu) {
        int bolumSonucu = ilkRandevu.getBolum().compareTo(ikinciRandevu.getBolum());
        if (bolumSonucu != 0) {
            return bolumSonucu;
        }
        return ilkRandevu.getSaat().compareTo(ikinciRandevu.getSaat());
    }
}