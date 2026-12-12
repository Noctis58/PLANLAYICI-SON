# APK yapma (bilgisayara bir şey kurmadan)

1. github.com'da ücretsiz hesap aç, yeni bir depo (repository) oluştur. Adı: planlayici, "Private" olabilir.
2. Bu klasörün içindekileri (www, .github, package.json, capacitor.config.json) depoya yükle.
   ".github" klasörü gizli olabilir, yüklerken dahil olduğundan emin ol.
3. Depoda "Actions" sekmesine gir, "APK olustur" işini seç, "Run workflow" de. Yaklaşık 5-8 dakika sürer.
4. İş bitince sayfanın altındaki "Artifacts" bölümünden planlayici-apk dosyasını indir, zipten çıkar, app-debug.apk dosyasını telefona gönder.
5. Telefonda dosyaya dokun, "bilinmeyen kaynaklardan yüklemeye izin ver" de, kur.

# Uygulamayı güncelleme
www/index.html dosyasını yenisiyle değiştirip depoya yükle, 3. adımdan devam et.

# Bildirimler
Uygulama ilk açıldığında bildirim izni ister, "İzin ver" de.
Android "Alarm ve hatırlatıcılar" izni isterse ayarlardan aç, bildirimler tam zamanında gelir.
Su hatırlatmaları uygulamayı her açtığında önümüzdeki 2 gün için yeniden kurulur.

# Kendi bildirim sesin
- Uygulama açıkken çalan ses: uygulamada Ayarlar > "Kendi bildirim sesim" ile yükle, kodla uğraşma.
- Uygulama kapalıyken gelen telefon bildirimlerinin sesi: ses dosyanı `ses` klasörüne bildirim.mp3 (ya da .wav/.ogg) adıyla koy, depoya yükle ve APK'yı yeniden oluştur.
  Dosya adı küçük harf olmalı, ses kısa olmalı. Android bu sesi derleme sırasında uygulamaya gömer, sonradan değiştirmek için APK'yı yeniden yapman gerekir.

# Bildirim panelinde hızlı su butonu
Uygulama açıldığında bildirim çubuğuna "Su paneli" kalıcı bir bildirim bırakır. Üzerindeki +250 ml / +500 ml
butonlarına uygulamayı açmadan basabilirsin. Uygulamayı sonra açınca bu sayılar kayda eklenir.
- Bu panel için depoya `native` ve `scripts` klasörlerini de yüklemelisin.
- Panel kodu derlenemezse iş, panelsiz sürümü yeniden derler ve Actions sayfasında sarı bir uyarı gösterir.
- Paneli kaydırıp kapatırsan uygulamayı yeniden açınca geri gelir. Ayarlar'dan tamamen kapatabilirsin.
- Telefon yeniden başlayınca panel, uygulamayı bir kez açana kadar görünmez.
