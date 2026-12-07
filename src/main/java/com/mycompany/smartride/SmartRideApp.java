package com.mycompany.smartride;

import com.mycompany.smartride.controller.SmartRideController;
import com.mycompany.smartride.model.PesananModel;
import com.mycompany.smartride.view.SmartRideView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Kelas utama: merangkai Model, View, dan Controller ke dalam Stage JavaFX.
 */
public class SmartRideApp extends Application {

    @Override
    public void start(Stage stage) {
        SmartRideView view = new SmartRideView();
        new SmartRideController(view, new PesananModel());

        stage.setTitle("Smart Ride");
        stage.setScene(new Scene(view.getRoot(), 440, 620));
        stage.show();
    }

    /**
     * Titik masuk aplikasi.
     *
     * @param args argumen command line (tidak dipakai)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
