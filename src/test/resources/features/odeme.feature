# language: tr
Özellik: Ödeme ve sipariş
  Bir müşteri olarak sepetimdeki ürünleri teslimat bilgilerimi girerek satın alabilmek ve
  ödeme özetinde tutarların doğru hesaplandığını görebilmek istiyorum.

  Geçmiş:
    Diyelim ki "standard_user" olarak giriş yaptım
    Ve sepetimde şu ürünler var:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |

  Senaryo: Geçerli teslimat bilgileriyle sipariş tamamlanır ve tutarlar doğru hesaplanır
    Eğer ki sepetten ödemeye geçip "Muhammed", "Doğan", "54050" bilgilerini girersem
    O zaman ödeme özetinde sepete eklediğim ürünler listelenmeli
    Ve ara toplam ürün fiyatlarının toplamına eşit olmalı
    Ve genel toplam ara toplam ile verginin toplamına eşit olmalı
    Eğer ki siparişi tamamlarsam
    O zaman "Thank you for your order!" teşekkür mesajını görmeliyim
    Ve sepet rozeti görünmemeli

  Senaryo taslağı: Eksik teslimat bilgisiyle ödemeye devam edilemez
    Eğer ki sepetten ödemeye geçip "<ad>", "<soyad>", "<posta>" bilgilerini girersem
    O zaman teslimat bilgileri sayfasında kalmalıyım
    Ve formda "<mesaj>" uyarısı görünmeli

    Örnekler:
      | ad       | soyad | posta | mesaj                          |
      |          | Doğan | 54050 | Error: First Name is required  |
      | Muhammed |       | 54050 | Error: Last Name is required   |
      | Muhammed | Doğan |       | Error: Postal Code is required |

  Senaryo: Ödeme iptal edilince ürünler sepette kalır
    Eğer ki sepetten ödemeye geçip ödemeyi iptal edersem
    O zaman sepet sayfasına dönmeliyim
    Ve sepet sayfasında yalnızca eklediğim ürünler listelenmeli
    Ve sepet rozetinde 2 görünmeli
