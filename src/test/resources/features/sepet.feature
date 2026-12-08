# language: tr
Özellik: Alışveriş sepeti
  Bir müşteri olarak beğendiğim ürünleri sepete ekleyip çıkarabilmek ve
  sepetimde ne olduğunu her sayfada görebilmek istiyorum.

  Geçmiş:
    Diyelim ki "standard_user" olarak giriş yaptım

  Senaryo: Birden fazla ürün sepete eklenir
    Eğer ki şu ürünleri sepete eklersem:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
      | Sauce Labs Onesie     |
    O zaman sepet rozetinde 3 görünmeli
    Ve sepet sayfasında yalnızca eklediğim ürünler listelenmeli

  Senaryo: Sepetten çıkarılan ürün sepette görünmez
    Eğer ki şu ürünleri sepete eklersem:
      | Sauce Labs Backpack     |
      | Sauce Labs Bolt T-Shirt |
    Ve "Sauce Labs Backpack" ürününü sepetten çıkarırsam
    O zaman sepet rozetinde 1 görünmeli
    Ve sepet sayfasında yalnızca eklediğim ürünler listelenmeli

  Senaryo: Son ürün çıkarılınca rozet kaybolur ve sepet boş kalır
    Eğer ki şu ürünleri sepete eklersem:
      | Sauce Labs Onesie |
    Ve "Sauce Labs Onesie" ürününü sepetten çıkarırsam
    O zaman sepet rozeti görünmemeli
    Ve sepet sayfası boş olmalı

  Senaryo: Sepet, sayfalar arasında gezinirken korunur
    Eğer ki şu ürünleri sepete eklersem:
      | Sauce Labs Fleece Jacket |
    Ve sepete gidip alışverişe devam edersem
    O zaman ürünler sayfasına yönlendirilmeliyim
    Ve sepet rozetinde 1 görünmeli
