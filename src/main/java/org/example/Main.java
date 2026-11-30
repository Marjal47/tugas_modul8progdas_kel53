package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Main extends Application {

    private static final String[] PRIORITAS = {"Tinggi", "Sedang", "Rendah"};

    private final ArrayList<Tugas> daftar = new ArrayList<>();

    private TextField inputJudul;
    private ComboBox<String> comboPrioritas;
    private ListView<String> listTugas;
    private Label labelStatus, labelJumlah;

    @Override
    public void start(Stage stage) {

        Label judul = new Label("DAFTAR TUGAS");
        judul.setFont(Font.font("Arial", 24));
        judul.setTextFill(Color.WHITE);

        inputJudul = new TextField();
        inputJudul.setPromptText("Tulis tugas baru");

        comboPrioritas = new ComboBox<>();
        comboPrioritas.getItems().addAll(PRIORITAS);
        comboPrioritas.getSelectionModel().selectFirst();

        Button btnTambah = new Button("Tambah");
        Button btnSelesai = new Button("Tandai Selesai");
        Button btnHapus = new Button("Hapus");

        listTugas = new ListView<>();
        listTugas.setPrefHeight(250);

        labelJumlah = new Label();
        labelJumlah.setTextFill(Color.WHITE);
        labelStatus = new Label("Silakan tambah tugas.");
        labelStatus.setTextFill(Color.WHITE);

        HBox barisInput = new HBox(10, inputJudul, comboPrioritas, btnTambah);
        HBox.setHgrow(inputJudul, Priority.ALWAYS);
        HBox barisTombol = new HBox(10, btnSelesai, btnHapus);

        VBox form = new VBox(12, barisInput, listTugas, barisTombol, labelJumlah, labelStatus);
        form.setPadding(new Insets(25));
        form.setMaxWidth(500);
        form.setStyle("-fx-background-color: rgba(255,255,255,0.15);"
                + "-fx-background-radius: 15;");

        // Event handling
        btnTambah.setOnAction(e -> tambahTugas());
        btnSelesai.setOnAction(e -> tandaiSelesai());
        btnHapus.setOnAction(e -> hapusTugas());

        VBox root = new VBox(25, judul, form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: linear-gradient("
                + "to bottom right, #141E30, #243B55);");

        refresh();

        Scene scene = new Scene(root, 600, 550);
        stage.setTitle("Daftar Tugas");
        stage.setScene(scene);
        stage.show();
    }

    private void tambahTugas() {
        String teks = inputJudul.getText().trim();

        if (teks.isEmpty()) {
            labelStatus.setText("Judul tugas tidak boleh kosong!");
            return;
        }

        Tugas t = new Tugas(teks, comboPrioritas.getValue());   // membuat objek
        daftar.add(t);
        inputJudul.clear();
        labelStatus.setText("Tugas \"" + teks + "\" ditambahkan.");
        refresh();
    }

    private void tandaiSelesai() {
        int index = listTugas.getSelectionModel().getSelectedIndex();

        if (index < 0) {
            labelStatus.setText("Pilih tugas dulu pada daftar.");
        } else {
            daftar.get(index).setSelesai(true);                 // setter
            labelStatus.setText("Tugas ditandai selesai.");
            refresh();
        }
    }

    private void hapusTugas() {
        int index = listTugas.getSelectionModel().getSelectedIndex();

        if (index < 0) {
            labelStatus.setText("Pilih tugas dulu pada daftar.");
        } else {
            daftar.remove(index);
            labelStatus.setText("Tugas dihapus.");
            refresh();
        }
    }

    private void refresh() {
        listTugas.getItems().clear();
        int jumlahSelesai = 0;

        for (Tugas t : daftar) {
            listTugas.getItems().add(t.toString());
            if (t.isSelesai()) {
                jumlahSelesai++;
            }
        }

        labelJumlah.setText("Total: " + daftar.size()
                + " | Selesai: " + jumlahSelesai
                + " | Belum: " + (daftar.size() - jumlahSelesai));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
