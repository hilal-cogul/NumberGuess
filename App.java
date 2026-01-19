import java.util.Scanner;

public class App {

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("=== YMU227 Sayı Tahmin Oyunu ===");

        // Aralık seçimi
        int secim = 0;
        while(secim != 1 && secim != 2){
            System.out.println("Aralık seç? (1) 1-100  (2) 1-1000 : ");
            secim = sayiAl(scan);
        }

        int altSinir = 1;
        int ustSinir = (secim == 1) ? 100 : 1000;

        // Deneme hakkı aralığa göre sabit
        int maxDeneme = (secim == 1) ? 7 : 10;

        // Süre sınırlaması 
        System.out.println("Süre sınırı olsun mu? (evet/hayır): ");
        String cevap = scan.nextLine().trim().toLowerCase();
        int sure = 0;
        if(cevap.equals("evet")){
            System.out.println("Varsayılan süreyi kullanmak için sıfıra basınız. Farklı bir süre kullanmak istiyorsanız saniye cinsinden süreyi giriniz:");
            System.out.println("Toplam süre (saniye): ");
            sure = sayiAl(scan);
            if(sure <= 0) sure = 60;
        }

        OyunAyarlari ayar = new OyunAyarlari(altSinir, ustSinir, maxDeneme, sure);   
        RandomSayiUretici uretici = new RandomSayiUretici(altSinir, ustSinir);
        SayiTahminOyunu oyun = new SayiTahminOyunu(ayar, uretici);

        System.out.println("\nOyun başladı... " + altSinir + " ile " + ustSinir + " arasında bir sayı tuttum. ");

        OyunDene sonDeneme = null;
        while(!oyun.oyunBittiMi()){
            System.out.println("Tahmininizi giriniz:");
            String giris = scan.nextLine().trim();
            if(giris.isEmpty()){
                System.out.println("Geçersiz giriş. Lütfen bir sayı giriniz.");
                continue;
            }

            int tahmin;
            try{
                tahmin = Integer.parseInt(giris);  //tahmin girişinin tam sayı olup olmadığı kontrol edilir.
            }catch(NumberFormatException e){        //geçersiz giriş durumunda uyarı yazısı verlir ve döngünün başına gidilir.
                System.out.println("Geçersiz sayı formatı. Tekrar deneyin.");
                continue;
            }

            if(tahmin < altSinir || tahmin > ustSinir){ //tahmin aralığı kontrolü yapılır.tahmin aralığa uygun değilse ekrana uyarı yazısı verilir ve döngünün başına gidilir.
                System.out.println("Tahmin değeriniz seçtiğiniz aralığın dışında. Lütfen aralığınıza uygun bir tahmin girin.");
                continue;
            }

            //  oyun şu an bittiyse yeni tahmin değerlendirmesi yapılmaması için kontrol kısmı eklenir.
            if (oyun.oyunBittiMi()) {
                System.out.println("Oyun zaten bitti. Yeni oyun başlatmak ister misiniz? (evet/hayır)");
                String yanit = scan.nextLine().trim().toLowerCase();
                if (yanit.equals("evet") ) {
                    // Aynı ayarlarla yeni oyun başlat
                    uretici = new RandomSayiUretici(altSinir, ustSinir);
                    oyun = new SayiTahminOyunu(ayar, uretici);
                    System.out.println("Yeni oyun başlatıldı. Tekrar tahmin yapabilirsiniz.");
                    continue; // döngü başına dön
                } else {
                    System.out.println("Oyun sonlandırılıyor.");
                    break; // döngüden çık
                }
            }

            sonDeneme = oyun.oyunTahminiDegerlendir(tahmin);  
            OyunDene.Sonuc sonuc = sonDeneme.getSonuc();  

            switch(sonuc){
                case BILDI:
                    System.out.println("Tebrikler! Sayıyı doğru bildiniz.");
                    System.out.println("Kaçıncı denemede bildiniz: " + sonDeneme.getDenemeSayisi());
                    break;
                case YUKSEK_IHTIMAL:
                    System.out.println("Tahmininiz tutulan sayıdan yüksek. Daha küçük bir sayı deneyin.");
                    break;
                case DUSUK_IHTIMAL:
                    System.out.println("Tahmininiz tutulan sayıdan düşük. Daha büyük bir sayı deneyin.");
                    break;
            }

            // Her tahminden sonra kalan bilgisi alma.
            System.out.println("Kalan deneme sayısı: " + oyun.getKalanDenemeSayisi());
            if(ayar.sureSinirliMi()){
                System.out.println("Kalan süre (saniye): " + oyun.getKalanSure());
            }
        }

        // Oyun bittiğinde ekrana sonuç bilgisi verme.
        if(oyun.oyuncuKazandiMi()){ 
            System.out.println("OYUNU KAZANDINIZ. TEBRİKLER!");
        } else {
            System.out.println("OYUNU KAYBETTİNİZ. TUTULAN SAYI: " + oyun.getTutulanSayi());
        }

        scan.close();  //scan nesnesi kapatılır ve kaynak sızıntısı önlenir.
    }

    // Tekrarlı okuma yapmak yerine geçerli bir tam sayı alınana kadar soran yardımcı metot
    private static int sayiAl(Scanner scan){
        while(true){  
            String s = scan.nextLine().trim();  //girdideki boşluklar temizlenir.
            try{
                return Integer.parseInt(s);  // girdiyi tam sayıya çevirme işlemi yapılır.
            }catch(NumberFormatException e){  //geçersiz giriş durumunda uyarı yazısı verlir ve döngünün başına gidilir.
                System.out.println("Geçersiz sayı, lütfen tekrar giriniz: ");
            }
        }
    }
}


