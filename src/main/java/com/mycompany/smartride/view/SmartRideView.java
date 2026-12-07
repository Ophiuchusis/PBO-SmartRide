package com.mycompany.smartride.view;

import com.mycompany.smartride.model.Tiket;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * View: hanya menyusun komponen tampilan dan menyediakan getter untuk Controller.
 * Tidak berisi logika bisnis.
 */
public class SmartRideView {
    private final VBox root;
    private final TextField tfNama = new TextField();
    private final TextField tfJarak = new TextField();
    private final CheckBox cbPelajar = new CheckBox("Penumpang Pelajar (diskon 50%)");
    private final Button btnPesan = new Button("Pesan Tiket");
    private final Button btnHapus = new Button("Hapus Terpilih");
    private final Button btnReset = new Button("Reset Semua");
    private final Label lblStatus = new Label();
    private final Label lblJumlah = new Label();
    private final Label lblTotal = new Label();
    private final ListView<Tiket> listPesanan = new ListView<>();

    /**
     * Membangun seluruh komponen tampilan Smart Ride.
     */
    public SmartRideView() {
        Label lblJudul = new Label("🚌 SMART RIDE");
        lblJudul.setMaxWidth(Double.MAX_VALUE);
        lblJudul.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white;"
                + "-fx-font-size: 22px; -fx-font-weight: bold; -fx-padding: 15 20;");

        tfNama.setPromptText("Contoh: Budi");
        tfJarak.setPromptText("Contoh: 10 (1-1000)");

        // Tombol Pesan Tiket (hijau)
        btnPesan.setMaxWidth(Double.MAX_VALUE);
        btnPesan.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white;"
                + "-fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 20; -fx-cursor: hand;");

        // Tombol Hapus Terpilih (merah)
        btnHapus.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white;"
                + "-fx-background-radius: 6; -fx-padding: 8 14; -fx-cursor: hand;");

        // Tombol Reset Semua (abu-abu)
        btnReset.setStyle("-fx-background-color: #64748b; -fx-text-fill: white;"
                + "-fx-background-radius: 6; -fx-padding: 8 14; -fx-cursor: hand;");

        // Label status (muncul setelah berhasil memesan)
        lblStatus.setStyle("-fx-text-fill: #16a34a; -fx-font-weight: bold;");
        lblTotal.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.add(new Label("Nama Penumpang:"), 0, 0);
        form.add(tfNama, 1, 0);
        form.add(new Label("Jarak (km):"), 0, 1);
        form.add(tfJarak, 1, 1);

        HBox barisTombol = new HBox(10, btnHapus, btnReset);

        VBox isi = new VBox(12, form, cbPelajar, btnPesan, lblStatus,
                new Label("Daftar Pesanan:"), lblJumlah, listPesanan,
                barisTombol, lblTotal);
        isi.setPadding(new Insets(20));

        root = new VBox(lblJudul, isi);
        root.setStyle("-fx-background-color: #f1f5f9;");
    }

    /** @return layout utama untuk dipasang ke Scene */
    public VBox getRoot() { return root; }

    /** @return kolom input nama penumpang */
    public TextField getTfNama() { return tfNama; }

    /** @return kolom input jarak */
    public TextField getTfJarak() { return tfJarak; }

    /** @return checkbox penumpang pelajar */
    public CheckBox getCbPelajar() { return cbPelajar; }

    /** @return tombol Pesan Tiket */
    public Button getBtnPesan() { return btnPesan; }

    /** @return tombol Hapus Terpilih */
    public Button getBtnHapus() { return btnHapus; }

    /** @return tombol Reset Semua */
    public Button getBtnReset() { return btnReset; }

    /** @return label status keberhasilan pemesanan */
    public Label getLblStatus() { return lblStatus; }

    /** @return label jumlah pesanan */
    public Label getLblJumlah() { return lblJumlah; }

    /** @return label total harga */
    public Label getLblTotal() { return lblTotal; }

    /** @return daftar tampilan pesanan */
    public ListView<Tiket> getListPesanan() { return listPesanan; }
}
