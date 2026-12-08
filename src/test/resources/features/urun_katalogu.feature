# language: tr
Özellik: Ürün kataloğu
  Bir müşteri olarak ürünleri istediğim ölçüte göre sıralayabilmek ve
  bir ürünün ayrıntılarına katalogdaki bilgilerle tutarlı biçimde bakabilmek istiyorum.

  Geçmiş:
    Diyelim ki "standard_user" olarak giriş yaptım

  Senaryo taslağı: Katalog seçilen ölçüte göre sıralanır
    Eğer ki ürünleri "<olcut>" seçeneğiyle sıralarsam
    O zaman ürünler <alan> göre <yon> sırada listelenmeli

    Örnekler:
      | olcut               | alan   | yon    |
      | Name (A to Z)       | ada    | artan  |
      | Name (Z to A)       | ada    | azalan |
      | Price (low to high) | fiyata | artan  |
      | Price (high to low) | fiyata | azalan |

  Senaryo: Ürün detay sayfası katalogdaki bilgilerle tutarlıdır
    Eğer ki katalogda "Sauce Labs Fleece Jacket" ürününün fiyatını not edip ürünü açarsam
    O zaman detay sayfasında "Sauce Labs Fleece Jacket" adı ve not ettiğim fiyat görünmeli
    Eğer ki ürünlere geri dönersem
    O zaman katalogda 6 ürün listelenmeli
