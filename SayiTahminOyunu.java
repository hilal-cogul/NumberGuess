

public class SayiTahminOyunu {
   private OyunAyarlari ayar;  //oyun ayarlarını tutan attribute
   private int tutulanSayi; 
   private int kalanDenemeSayisi; 
   private Sayac sayac;  
   private boolean oyunbittiMi=false;  
   private boolean oyuncuKazandiMi=false;  
   
   public SayiTahminOyunu(OyunAyarlari ayar , RandomSayiUretici uretici){
       this.ayar=ayar;
       this.tutulanSayi=uretici.sayiUret();
       this.kalanDenemeSayisi=ayar.getMaxDeneme();
       if(ayar.sureSinirliMi()){             // oyun süresi snırlı ise sayac başlatılır
           sayac=new Sayac(ayar.getSure());     
           sayac.baslat();  
       }
     }

   public OyunDene oyunTahminiDegerlendir (int tahmin){     
      if(oyunBittiMi())  throw new IllegalStateException(" oyun bitti. yeni bir oyun başlatınız");  //oyun bitmişse yeni bir oyun başlatılması gerektiği için IllegalStateException fırlatılır.

         OyunDene.Sonuc sonuc;      //tahminin sonucunu tutan değişken
         if(tahmin==tutulanSayi){ 
            sonuc=OyunDene.Sonuc.BILDI;
            oyuncuKazandiMi=true;   
            oyunbittiMi=true;
         } else if(tahmin>tutulanSayi){
            sonuc=OyunDene.Sonuc.YUKSEK_IHTIMAL;
         } else{
            sonuc=OyunDene.Sonuc.DUSUK_IHTIMAL;
         } 

         OyunDene deneme=new OyunDene(tahmin , sonuc , ayar.getMaxDeneme()-kalanDenemeSayisi +1); //kalan deneme sayısı her tahminde azaltılır.
         kalanDenemeSayisi--; //

         if(kalanDenemeSayisi<=0 && !oyuncuKazandiMi) oyunbittiMi=true;  //deneme hakkı bittiyse oyun biter.
         if(ayar.sureSinirliMi() && sayac.sureBittiMi()) oyunbittiMi=true;  //süre bittiyse oyun biter.
         return deneme;
      }

      public boolean oyunBittiMi(){  //oyunun bitip bitmediğini kontrol eder
         return oyunbittiMi || (ayar.sureSinirliMi() && sayac.sureBittiMi());    
      }

      public boolean oyuncuKazandiMi() { return oyuncuKazandiMi;}  //oyuncunun kazanıp kazanmadığını döner.
      public int getTutulanSayi() { return tutulanSayi;}          //tutulan sayıyı döndürür.
      public int getKalanDenemeSayisi() { return kalanDenemeSayisi;}  //kalan deneme sayısını döndürür.
      public int getKalanSure() {
         return ayar.sureSinirliMi() ? sayac.kalanZaman() : -1 ;   //kalan süreyi döndürür. süre sınırlı değilse -1 döner.
     }
}
