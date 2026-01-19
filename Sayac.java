public class Sayac {
    private int toplamZaman;
    private long baslamaZamani=0;

    public Sayac(int toplamZaman){ // toplam zamanı saniye cinsinden alır.
        this.toplamZaman=toplamZaman;
    }

    public void baslat(){
        baslamaZamani=System.currentTimeMillis();  //başlama zamanını milisaniye cinsinden alır.
    }

    public int kalanZaman(){
        if(baslamaZamani==0) return toplamZaman;  //sayaç başlatılmamışsa toplam zamanı döner.
        long gecenZaman= (System.currentTimeMillis()-baslamaZamani)/1000;  //zamanıı saniye cinsine çevirir.
        int kalanSure=(int)(toplamZaman-gecenZaman);  //kalan süreyi hesaplar ve geri döndürür.
        return Math.max(kalanSure,0 );  //kalan süre negatifse sıfır döner.
    }

    public boolean sureBittiMi(){
        return kalanZaman()<=0;  //kalan zaman sıfır veya negatifse süre bitmiştir
    }
}
