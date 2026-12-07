package com.mycompany.smartride.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Model: menyimpan daftar pesanan tiket beserta seluruh aturan validasinya.
 * Tidak mengetahui apa pun tentang tampilan (tombol, alert, label).
 */
public class PesananModel {
    public static final int MAKS_PESANAN = 10;
    public static final int MAKS_NAMA = 30;
    public static final int JARAK_MIN = 1;
    public static final int JARAK_MAKS = 1000;

    private final ObservableList<Tiket> dataPesanan = FXCollections.observableArrayList();

    /**
     * @return daftar pesanan yang bisa diamati (observable) oleh Controller/View
     */
    public ObservableList<Tiket> getDataPesanan() {
        return dataPesanan;
    }

    /**
     * Memvalidasi input lalu menambahkan tiket ke daftar pesanan.
     *
     * @param nama      nama penumpang (huruf dan spasi, maks. {@value #MAKS_NAMA} karakter)
     * @param jarakText jarak dalam km sebagai teks (angka bulat {@value #JARAK_MIN} - {@value #JARAK_MAKS})
     * @param pelajar   true jika penumpang pelajar (diskon 50%)
     * @return tiket yang berhasil ditambahkan
     * @throws NumberFormatException    jika jarak bukan angka bulat
     * @throws IllegalArgumentException jika input kosong, nama tidak valid,
     *                                  jarak di luar rentang, atau kapasitas penuh
     */
    public Tiket tambahTiket(String nama, String jarakText, boolean pelajar) {
        nama = nama.trim();
        jarakText = jarakText.trim();

        if (nama.isEmpty() || jarakText.isEmpty()) {
            throw new IllegalArgumentException("Nama dan jarak wajib diisi!");
        }
        if (!nama.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("Nama hanya boleh berisi huruf dan spasi!");
        }
        if (nama.length() > MAKS_NAMA) {
            throw new IllegalArgumentException("Nama maksimal " + MAKS_NAMA + " karakter!");
        }

        // huruf, desimal, atau angka terlalu besar melempar NumberFormatException
        int jarak = Integer.parseInt(jarakText);

        if (jarak < JARAK_MIN || jarak > JARAK_MAKS) {
            throw new IllegalArgumentException(
                    "Jarak harus antara " + JARAK_MIN + " - " + JARAK_MAKS + " km!");
        }
        if (dataPesanan.size() >= MAKS_PESANAN) {
            throw new IllegalArgumentException("Kapasitas pesanan penuh! (maks. " + MAKS_PESANAN + ")");
        }

        // polimorfisme: Tiket atau TiketPelajar
        Tiket tiket = pelajar ? new TiketPelajar(nama, jarak) : new Tiket(nama, jarak);
        dataPesanan.add(tiket);
        return tiket;
    }

    /**
     * Menghapus satu pesanan.
     *
     * @param index posisi pesanan di daftar
     * @throws IndexOutOfBoundsException jika index tidak valid
     */
    public void hapusTiket(int index) {
        dataPesanan.remove(index);
    }

    /**
     * Menghapus semua pesanan.
     */
    public void resetPesanan() {
        dataPesanan.clear();
    }

    /**
     * @return total tarif seluruh pesanan dalam rupiah
     */
    public double hitungTotal() {
        double total = 0;
        for (Tiket t : dataPesanan) {
            total += t.hitungTarif();
        }
        return total;
    }
}
