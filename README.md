# Smart Ride

Aplikasi JavaFX pemesanan tiket bus. Penumpang mengisi nama dan jarak (km), tarif Rp 5.000/km,
pelajar mendapat diskon 50%. Maksimal 10 pesanan, total harga dihitung otomatis.

## Struktur MVC

| Lapisan | Kelas | Tugas |
|---|---|---|
| Model | `Tiket`, `TiketPelajar`, `PesananModel` | Data tiket, perhitungan tarif, validasi input, daftar pesanan |
| View | `SmartRideView` | Menyusun komponen GUI JavaFX (tanpa logika bisnis) |
| Controller | `SmartRideController` | Menangani event tombol, memanggil Model, memperbarui View, menampilkan alert |
| Main | `SmartRideApp` | Merangkai Model + View + Controller ke dalam Stage |

```
src/main/java/com/mycompany/smartride/
├── SmartRideApp.java
├── model/        Tiket, TiketPelajar, PesananModel
├── view/         SmartRideView
└── controller/   SmartRideController
src/test/java/com/mycompany/smartride/model/   TiketTest, PesananModelTest
```

## Prasyarat
- JDK 17+ (sesuaikan dengan `pom.xml`)
- Maven
- JavaFX (`javafx-controls`) dan JUnit 5 (`junit-jupiter`, scope `test`) di `pom.xml`

## Menjalankan program
```
mvn clean javafx:run
```
(atau Run `SmartRideApp.java` dari IDE)

## Menjalankan pengujian
```
mvn test
```
atau klik kanan folder `src/test/java` > Run Tests di IDE.
