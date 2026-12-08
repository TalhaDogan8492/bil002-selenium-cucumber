# language: tr
Özellik: Mağazaya giriş ve çıkış
  Bir müşteri olarak mağazaya kendi kullanıcı adımla girebilmek ve işim bitince çıkabilmek istiyorum;
  hatalı ya da eksik bilgiyle giriş yapılamamalı, çıkış yapınca korumalı sayfalar kapanmalı.

  Geçmiş:
    Diyelim ki giriş sayfasını açtım

  Senaryo: Standart kullanıcı giriş yapınca ürün kataloğunu görür
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    O zaman ürünler sayfasına yönlendirilmeliyim
    Ve sayfa başlığı "Products" olmalı
    Ve katalogda 6 ürün listelenmeli

  Senaryo taslağı: Hatalı veya eksik bilgiyle giriş reddedilir
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    O zaman giriş sayfasında olmalıyım
    Ve "<mesaj>" giriş uyarısını görmeliyim

    Örnekler:
      | kullanici       | sifre        | mesaj                                                                     |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | standard_user   | Secret_Sauce | Epic sadface: Username and password do not match any user in this service |
      | standard_user   |              | Epic sadface: Password is required                                        |
      |                 |              | Epic sadface: Username is required                                        |

  Senaryo: Çıkış yapan kullanıcı korumalı sayfaya adresle bile giremez
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    Ve menüden çıkış yaparsam
    O zaman giriş sayfasında olmalıyım
    Eğer ki ürünler sayfasının adresine doğrudan gidersem
    O zaman giriş sayfasında olmalıyım
    Ve "Epic sadface: You can only access '/inventory.html' when you are logged in." giriş uyarısını görmeliyim
