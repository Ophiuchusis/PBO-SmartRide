package com.mycompany.smartride.controller;

import java.util.Optional;

import com.mycompany.smartride.model.PesananModel;
import com.mycompany.smartride.model.Tiket;
import com.mycompany.smartride.view.SmartRideView;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

/**
 * Controller: menangkap event dari View, meneruskannya ke Model,
 * lalu menampilkan hasilnya kembali ke View.
 */
public class SmartRideController {
    private final SmartRideView view;
    private final PesananModel model;

    /**
     * Menghubungkan View dan Model, lalu memasang seluruh event handler.
     *
     * @param view  tampilan aplikasi
     * @param model data dan logika pesanan
     */
    public SmartRideController(SmartRideView view, PesananModel model) {
        this.view = view;
        this.model = model;
        view.getListPesanan().setItems(model.getDataPesanan());
        perbaruiRingkasan();
        initController();
    }

    private void initController() {
        // Setiap kali daftar berubah (tambah/hapus/reset), counter dan total diperbarui otomatis.
        model.getDataPesanan().addListener(
                (javafx.collections.ListChangeListener<Tiket>) c -> perbaruiRingkasan());

        view.getBtnPesan().setOnAction(e -> pesanTiket());
        view.getBtnHapus().setOnAction(e -> hapusTerpilih());
        view.getBtnReset().setOnAction(e -> resetSemua());
    }

    private void perbaruiRingkasan() {
        view.getLblJumlah().setText(
                "Pesanan: " + model.getDataPesanan().size() + "/" + PesananModel.MAKS_PESANAN);
        view.getLblTotal().setText("Total: Rp " + Tiket.formatRupiah(model.hitungTotal()));
    }

    private void pesanTiket() {
        view.getLblStatus().setText("");
        try {
            Tiket tiket = model.tambahTiket(view.getTfNama().getText(),
                    view.getTfJarak().getText(), view.getCbPelajar().isSelected());
            view.getLblStatus().setText(
                    "✔ Tiket atas nama " + tiket.getNamaPenumpang() + " berhasil dipesan!");
            view.getTfNama().clear();
            view.getTfJarak().clear();
            view.getCbPelajar().setSelected(false);
        } catch (NumberFormatException ex) {
            tampilkanAlert(AlertType.ERROR, "Jarak harus berupa angka bulat!");
        } catch (IllegalArgumentException ex) {
            tampilkanAlert(AlertType.WARNING, ex.getMessage());
        }
    }

    private void hapusTerpilih() {
        int index = view.getListPesanan().getSelectionModel().getSelectedIndex();
        if (index < 0) {
            tampilkanAlert(AlertType.WARNING, "Pilih dulu pesanan yang ingin dihapus!");
            return;
        }
        model.hapusTiket(index);
        view.getLblStatus().setText("");
    }

    // Hapus semua pesanan (dengan konfirmasi OK/Cancel)
    private void resetSemua() {
        Alert konfirmasi = new Alert(AlertType.CONFIRMATION, "Hapus semua pesanan?",
                ButtonType.OK, ButtonType.CANCEL);
        konfirmasi.setHeaderText(null);
        Optional<ButtonType> hasil = konfirmasi.showAndWait();
        if (hasil.isPresent() && hasil.get() == ButtonType.OK) {
            model.resetPesanan();
            view.getLblStatus().setText("");
        }
    }

    private void tampilkanAlert(AlertType tipe, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
