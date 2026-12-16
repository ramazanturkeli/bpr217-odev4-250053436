package yapi;

import java.util.List;

public class Yardimci {
    public static <T> void listeyiYazdir(String baslik, List<T> liste) {
        System.out.println(baslik);
        if (liste == null || liste.isEmpty()) {
            System.out.println("Kayıt bulunamadı.");
            return;
        }
        for (int i = 0; i < liste.size(); i++) {
            System.out.println((i + 1) + ". " + liste.get(i));
        }
    }
}