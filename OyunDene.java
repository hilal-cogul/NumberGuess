public class OyunDene {
    public enum Sonuc{ BILDI , YUKSEK_IHTIMAL , DUSUK_IHTIMAL};

    private int tahminDegeri;
    private Sonuc sonuc;
    private int denemeSayisi;
    private long kalanZamanMilisaniye;

    public OyunDene(int tahminDegeri , Sonuc sonuc , int denemeSayisi){ //mevcut kalanZamanMilisaniye bilinmiyorsa üç parametreli constructor kullanılır.
        this(tahminDegeri, sonuc, denemeSayisi,  0L);
    }

    public OyunDene(int tahminDegeri , Sonuc sonuc , int denemeSayisi, long kalanZamanMilisaniye){
        this.tahminDegeri=tahminDegeri;
        this.sonuc=sonuc;                                       //eğer kalan zaman (ms cinsinden) biliniyorsa bu constructor kullanılır.
        this.denemeSayisi=denemeSayisi;
        this.kalanZamanMilisaniye = kalanZamanMilisaniye;
    }


    public int getTahminDegeri(){
        return tahminDegeri;
    }
    public Sonuc getSonuc(){
        return sonuc;
    }
    public int getDenemeSayisi(){
        return denemeSayisi;
    }

    public long getKalanZamanMilisaniye() { //kalan zamanı milisaniye cinsinden döndürür. eğer bilinmiyorsa 0 döner.
        return kalanZamanMilisaniye;
    }

    public int getKalanSureSaniye() {
        return (int) (kalanZamanMilisaniye / 1000L);    //kalan zamanı milisaniyeden saniyeye çevirir.
    }
}
