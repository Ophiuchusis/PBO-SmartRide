package com.mycompany.smartride.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit test untuk {@link PesananModel}: skenario normal, kasus batas, dan exception.
 */
public class PesananModelTest {
    private final PesananModel model = new PesananModel();

    /**
     * Skenario normal: dua tiket (reguler dan pelajar) berhasil ditambahkan
     * dan total tarifnya dihitung dengan benar.
     */
    @Test
    void testTambahTiketDanTotalNormal() {
        model.tambahTiket("Budi", "10", false); // reguler: 10 km x 5.000 = 50.000
        model.tambahTiket("Siti", "10", true);  // pelajar: diskon 50% = 25.000
        assertEquals(2, model.getDataPesanan().size());
        assertEquals(75000.0, model.hitungTotal(), 0.001);
    }

    /**
     * Kasus batas: jarak terkecil (1 km) dan terbesar (1000 km) harus diterima.
     */
    @Test
    void testJarakBatasMinimumDanMaksimum() {
        assertDoesNotThrow(() -> model.tambahTiket("Budi", "1", false));
        assertDoesNotThrow(() -> model.tambahTiket("Budi", "1000", false));
    }

    /**
     * Exception: jarak bukan angka, jarak di luar rentang, dan nama berisi angka
     * harus ditolak dengan exception.
     */
    @Test
    void testInputTidakValidMelemparException() {
        assertThrows(NumberFormatException.class, () -> model.tambahTiket("Budi", "abc", false));
        assertThrows(IllegalArgumentException.class, () -> model.tambahTiket("Budi", "1001", false));
        assertThrows(IllegalArgumentException.class, () -> model.tambahTiket("123", "10", false));
    }
}