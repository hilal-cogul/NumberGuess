/* bu dosyada sayı tahmin oyununda kullanılacak olan değişkenler verilmiş olup değişkenler private olarak tanımlanmıştır. 
*  ana classta kullanılabilmeleri için public methodları oluşturulmuştur. 
*  attributelerin ana classta değiştirilmesi için getter methodları yazılmıştır.
*/
public class OyunAyarlari {
    private int  altSinir;      // attributelerin private tanımlarının yapılmasının amacı kullanıcının program üzerindeki etkisni azaltmak ve karmaşıklıkların önüne geçmektir.
    private int ustSinir;
    private int maxDeneme;
    private int sure;

    public OyunAyarlari(int altSinir , int ustSinir , int maxDeneme , int sure){  //constructor methodu tanımlarken attributelere parametreleri atanmıştır.
        this.altSinir=altSinir;   // this anahtar kelimesiyle attributelere erişim yapılırken parametrelerle karışıklık yaşanmaması sağlanmıştır
        this.ustSinir=ustSinir;
        this.maxDeneme=maxDeneme;
        this.sure=sure;
    }

    public int getAltSinir(){  // getter  metodları ile private attributelere dışardan erişim imkanı sağlanmıştır.
        return altSinir;
    }
    public int getUstSinir(){
        return ustSinir;
    }
     public int getMaxDeneme(){
        return maxDeneme;
    }
     public int getSure(){
        return sure;
    }

    public boolean sureSinirliMi(){  // oyun süresinin sınırlı olup olmadığını kontrol eden etmek için sureSinirliMi methodu oluşturulmuştur.
        return sure>0;  // eğer sure 0 dan büyükse true döner yani süre sınırlıdır.
    }
}
