package yapi;

import java.util.ArrayList;
import java.util.List;

public class Kuyruk<T> {
    private final List<T> elemanlar = new ArrayList<>();

    public void ekle(T eleman) {
        elemanlar.add(eleman);
    }

    public T siradakiniAl() {
        if (bosMu()) {
            throw new IllegalStateException("Sıra boş.");
        }
        return elemanlar.remove(0);
    }

    public T ilkineBak() {
        if (bosMu()) {
            return null;
        }
        return elemanlar.get(0);
    }

    public boolean bosMu() {
        return elemanlar.isEmpty();
    }

    public int boyut() {
        return elemanlar.size();
    }
}