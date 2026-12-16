package siralama;

import java.util.Comparator;
import model.Randevu;

public class SaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu ilkRandevu, Randevu ikinciRandevu) {
        return ilkRandevu.getSaat().compareTo(ikinciRandevu.getSaat());
    }
}