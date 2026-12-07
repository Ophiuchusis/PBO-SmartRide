package com.mycompany.smartride.model;

import java.util.Locale;

/**
 * Tiket penumpang biasa (Reguler). Menjadi class induk (parent) untuk jenis tiket lain.
 */
public class Tiket {
    private static final double TARIF_PER_KM = 5000.0; // Rp 5.000 per km

    private final String namaPenumpang;
    private final int jarakKm;

    /**
     * Membuat tiket baru.
     *
     * @param namaPenumpang nama penumpang
     * @param jarakKm       jarak perjalanan dalam kilometer
     */
    public Tiket(String namaPenumpang, int jarakKm) {
        this.namaPenumpang = namaPenumpang;
        this.jarakKm = jarakKm;
    }

    /**
     * @return nama penumpang pemilik tiket
     */
    public String getNamaPenumpang() {
        return namaPenumpang;
    }

    /**
     * Menghitung tarif tiket.
     *
     * @return tarif dalam rupiah (jarak x tarif per km)
     */
    public double hitungTarif() {
        return jarakKm * TARIF_PER_KM;
    }

    /**
     * Memformat angka gaya Indonesia, contoh 25000 menjadi "25.000".
     *
     * @param nilai angka yang akan diformat
     * @return teks angka berformat Indonesia
     */
    public static String formatRupiah(double nilai) {
        return String.format(new Locale("id", "ID"), "%,.0f", nilai);
    }

    /**
     * @return ringkasan tiket: nama, jarak, dan tarif
     */
    public String getInfo() {
        return namaPenumpang + " | " + jarakKm + " km | Rp " + formatRupiah(hitungTarif());
    }

    /**
     * Dipakai ListView untuk menampilkan teks tiap item.
     *
     * @return sama dengan {@link #getInfo()}
     */
    @Override
    public String toString() {
        return getInfo();
    }
}
