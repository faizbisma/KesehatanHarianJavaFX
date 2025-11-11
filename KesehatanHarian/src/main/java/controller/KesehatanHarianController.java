package controller;

import model.KesehatanHarian;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;


public class KesehatanHarianController implements Initializable {

    @FXML private TableView<KesehatanHarian> tabelKesehatan;
    @FXML private TableColumn<KesehatanHarian, LocalDate> colTanggal;
    @FXML private TableColumn<KesehatanHarian, Double> colBeratBadan;
    @FXML private TableColumn<KesehatanHarian, String> colMood;
    @FXML private TableColumn<KesehatanHarian, Integer> colDurasiTidur;
    @FXML private TableColumn<KesehatanHarian, String> colTingkatStres; 

    @FXML private DatePicker inputTanggal;
    @FXML private TextField inputBeratBadan;
    @FXML private TextArea inputMood;
    @FXML private TextField inputDurasiTidur;
    @FXML private ChoiceBox<String> inputTingkatStres;

    private ObservableList<KesehatanHarian> dataKesehatan;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
     
        dataKesehatan = FXCollections.observableArrayList();
        dataKesehatan.add(new KesehatanHarian(LocalDate.now().minusDays(1), 65.5, "Senang dan Produktif", 7, "Rendah"));
        dataKesehatan.add(new KesehatanHarian(LocalDate.now(), 65.8, "Agak Lelah", 6, "Sedang"));

        inputTingkatStres.setItems(FXCollections.observableArrayList("Rendah", "Sedang", "Tinggi"));
        inputTingkatStres.setValue("Rendah"); // Nilai default

        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colBeratBadan.setCellValueFactory(new PropertyValueFactory<>("beratBadan"));
        colMood.setCellValueFactory(new PropertyValueFactory<>("mood"));
        colDurasiTidur.setCellValueFactory(new PropertyValueFactory<>("durasiTidur"));
        colTingkatStres.setCellValueFactory(new PropertyValueFactory<>("tingkatStres"));
       
        tabelKesehatan.setItems(dataKesehatan);

        tabelKesehatan.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> tampilkanDetailKesehatan(newValue));
    }

    private void tampilkanDetailKesehatan(KesehatanHarian kesehatan) {
        if (kesehatan != null) {
            inputTanggal.setValue(kesehatan.getTanggal());
            inputBeratBadan.setText(String.valueOf(kesehatan.getBeratBadan()));
            inputMood.setText(kesehatan.getMood());
            inputDurasiTidur.setText(String.valueOf(kesehatan.getDurasiTidur()));
            inputTingkatStres.setValue(kesehatan.getTingkatStres());
        } else {
            
            kosongkanInput();
        }
    }

  
    @FXML
    private void handleTambah() {
        if (isInputValid()) {
            KesehatanHarian baru = new KesehatanHarian(
                inputTanggal.getValue(),
                Double.parseDouble(inputBeratBadan.getText()),
                inputMood.getText(),
                Integer.parseInt(inputDurasiTidur.getText()),
                inputTingkatStres.getValue()
            );
            dataKesehatan.add(baru);
            kosongkanInput();
        }
    }

    @FXML
    private void handleUbah() {
        KesehatanHarian selectedKesehatan = tabelKesehatan.getSelectionModel().getSelectedItem();
        if (selectedKesehatan != null && isInputValid()) {

            selectedKesehatan.setTanggal(inputTanggal.getValue());
            selectedKesehatan.setBeratBadan(Double.parseDouble(inputBeratBadan.getText()));
            selectedKesehatan.setMood(inputMood.getText());
            selectedKesehatan.setDurasiTidur(Integer.parseInt(inputDurasiTidur.getText()));
            selectedKesehatan.setTingkatStres(inputTingkatStres.getValue());

            tabelKesehatan.refresh(); 
            kosongkanInput();
        } else if (selectedKesehatan == null) {
            showAlert("Peringatan", "Tidak ada data yang dipilih untuk diubah.", AlertType.WARNING);
        }
    }

    @FXML
    private void handleHapus() {
        KesehatanHarian selectedKesehatan = tabelKesehatan.getSelectionModel().getSelectedItem();
        if (selectedKesehatan != null) {
            // Hapus dari ObservableList. TableView otomatis refresh.
            dataKesehatan.remove(selectedKesehatan); 
        } else {
            showAlert("Peringatan", "Tidak ada data yang dipilih untuk dihapus.", AlertType.WARNING);
        }
        kosongkanInput();
    }
    

    private boolean isInputValid() {
        String errorMessage = "";

        if (inputTanggal.getValue() == null) {
            errorMessage += "Tanggal belum dipilih!\n"; 
        }
        try {
            Double.parseDouble(inputBeratBadan.getText());
        } catch (NumberFormatException e) {
            errorMessage += "Berat Badan harus berupa angka (contoh: 65.5)!\n";
        }
        if (inputMood.getText() == null || inputMood.getText().length() == 0) {
            errorMessage += "Mood/Perasaan belum diisi!\n"; 
        }
        try {
            Integer.parseInt(inputDurasiTidur.getText());
        } catch (NumberFormatException e) {
            errorMessage += "Durasi Tidur harus berupa bilangan bulat!\n";
        }
        
        if (errorMessage.length() == 0) {
            return true;
        } else {
            showAlert("Input Tidak Valid", "Mohon koreksi field yang error:", AlertType.ERROR, errorMessage);
            return false;
        }
    }

    private void kosongkanInput() {
        inputTanggal.setValue(null);
        inputBeratBadan.setText("");
        inputMood.setText("");
        inputDurasiTidur.setText("");
        inputTingkatStres.setValue("Rendah"); // Reset ke nilai default
        tabelKesehatan.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String header, AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.showAndWait();
    }
    private void showAlert(String title, String header, AlertType type, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        if (content != null) {
             alert.setContentText(content);
        }
        alert.showAndWait();
    }
}