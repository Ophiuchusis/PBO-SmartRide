package com.mycompany.smartride.model;

/**
 * Tiket pelajar dengan diskon 50%, ditandai label [PELAJAR].
 */
public class TiketPelajar extends Tiket {
    private static final double DISKON_PELAJAR = 0.5;

    /**
     * Membuat tiket pelajar.
     *
     * @param namaPenumpang nama penumpang
     * @param jarakKm       jarak perjalanan dalam kilometer
     */
    public TiketPelajar(String namaPenumpang, int jarakKm) {
        super(namaPenumpang, jarakKm);
    }

    /**
     * Menghitung tarif setelah diskon pelajar.
     *
     * @return tarif reguler dikurangi diskon 50%
     */
    @Override
    public double hitungTarif() {
        return super.hitungTarif() - (super.hitungTarif() * DISKON_PELAJAR);
    }

    /**
     * @return ringkasan tiket dengan awalan [PELAJAR]
     */
    @Override
    public String getInfo() {
        return "[PELAJAR] " + super.getInfo();
    }
}
