import java.util.Random;  //random sayı üretmek için eklenmesi gereken sınıftır.

public class RandomSayiUretici {

    private int altSinir , ustSinir;
    private Random rastgeleSayi = new Random();  // Random sınıfından rastgeleSayi adında bir nesne oluşturulmuştur.

    public RandomSayiUretici(int altSinir, int ustSinir){    //constructor methodu tanımlarken attributelere parametreleri atanmıştır.
        this.altSinir=altSinir;   // this anahtar kelimesiyle attributelere erişim yapılırken parametrelerle karışıklık yaşanmaması sağlanmıştır.
        this.ustSinir=ustSinir;
    }

    public int sayiUret(){      //random sayı üretimi sayiUret methodu ile sağlanır.
        return rastgeleSayi.nextInt(ustSinir-altSinir + 1) + altSinir;  //alt ve üst sınırlar dahil olmak üzere sayı üretilmesi sağlanır.
    }
}