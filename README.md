🎮 Sayı Tahmin Oyunu 

Bu proje, Java programlama dili ile geliştirilmiş, kullanıcı etkileşimli bir sayı tahmin oyunudur. Proje, Nesne Yönelimli Programlama (OOP) ilkelerini (kapsülleme, modülerlik, sınıflar arası ilişki) uygulamalı olarak göstermek amacıyla tasarlanmıştır.

✨ Özellikler
Dinamik Zorluk Seviyeleri: Kullanıcı, 1-100 (7 deneme) veya 1-1000 (10 deneme) aralıklarından birini seçebilir.

Zaman Sınırlaması: Opsiyonel olarak devreye alınabilen, saniye bazlı geri sayım sayacı.

Gelişmiş Geri Bildirim: Her tahminde sayının "yüksek" veya "düşük" olduğuna dair yönlendirme ve kalan hak/süre bilgisi.

Hata Yönetimi: Geçersiz karakter girişleri veya aralık dışı tahminler için kullanıcı dostu uyarılar.

Modüler Mimari: Oyun mantığı, ayarlar ve kullanıcı arayüzü birbirinden ayrılmıştır.

🛠 Teknik Mimari
Proje aşağıdaki sınıflardan oluşmaktadır:

App.java: Uygulamanın giriş noktasıdır; kullanıcı girişlerini yönetir ve oyun döngüsünü kontrol eder.

SayiTahminOyunu.java: Oyunun temel mantığını, kazanma/kaybetme durumlarını ve tahmin değerlendirmelerini barındırır.

OyunAyarlari.java: Oyunun sınırlarını, maksimum deneme hakkını ve süre parametrelerini yönetir.

Sayac.java: Süre kısıtlamalı oyunlar için zaman takibini milisaniye hassasiyetinde gerçekleştirir.

OyunDene.java: Her bir tahmin denemesinin sonucunu (BILDI, YUKSEK_IHTIMAL, DUSUK_IHTIMAL) ve metadata bilgilerini tutan veri yapısıdır.

RandomSayiUretici.java: Belirlenen aralıkta rastgele tam sayı üretimi sağlar.

🚀 Kurulum ve Çalıştırma
Gereksinimler
Java Development Kit (JDK) 8 veya üzeri.

Çalıştırma Adımları
Depoyu klonlayın:

Bash

git clone https://github.com/kullaniciadi/sayi-tahmin-oyunu.git
Proje dizinine gidin:

Bash

cd sayi-tahmin-oyunu
Dosyaları derleyin:

Bash

javac *.java
Uygulamayı başlatın:

Bash

java App

🎮 Nasıl Oynanır?

Uygulama başladığında sizden bir tahmin aralığı seçmeniz istenir (1-100 veya 1-1000).

Zaman sınırı isteyip istemediğinizi belirtin. Eğer isterseniz, varsayılan (60 sn) veya kendi belirlediğiniz bir süreyi girebilirsiniz.

Tahminlerinizi yapın. Sistem sizi her seferinde sayının büyüklüğüne göre yönlendirecektir.

Deneme hakkınız veya süreniz dolmadan sayıyı bulmaya çalışın!.

Geliştirme Notları

Projede kullanıcıdan alınan veriler Scanner sınıfı ile asenkron olmadan işlenmektedir.

sayiAl gibi yardımcı metotlar ile NumberFormatException hataları merkezi olarak yönetilmiştir.
