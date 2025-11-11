package model;

import java.time.LocalDate;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class KesehatanHarian {
   
    private final ObjectProperty<LocalDate> tanggal;
    private final DoubleProperty beratBadan; // Atribut 1
    private final StringProperty mood;       // Atribut 2
    private final IntegerProperty durasiTidur; // Atribut 3

    private final StringProperty tingkatStres;

    public KesehatanHarian(LocalDate tanggal, double beratBadan, String mood, int durasiTidur, String tingkatStres) {
        this.tanggal = new SimpleObjectProperty<>(tanggal);
        this.beratBadan = new SimpleDoubleProperty(beratBadan);
        this.mood = new SimpleStringProperty(mood);
        this.durasiTidur = new SimpleIntegerProperty(durasiTidur);
        this.tingkatStres = new SimpleStringProperty(tingkatStres);
    }


    public ObjectProperty<LocalDate> tanggalProperty() {
        return tanggal;
    }
    public DoubleProperty beratBadanProperty() {
        return beratBadan;
    }
    public StringProperty moodProperty() {
        return mood;
    }
    public IntegerProperty durasiTidurProperty() {
        return durasiTidur;
    }
    public StringProperty tingkatStresProperty() {
        return tingkatStres;
    }
    
    
    public LocalDate getTanggal() { return tanggal.get(); }
    public void setTanggal(LocalDate tanggal) { this.tanggal.set(tanggal); }
    
    public double getBeratBadan() { return beratBadan.get(); }
    public void setBeratBadan(double beratBadan) { this.beratBadan.set(beratBadan); }

    public String getMood() { return mood.get(); }
    public void setMood(String mood) { this.mood.set(mood); }

    public int getDurasiTidur() { return durasiTidur.get(); }
    public void setDurasiTidur(int durasiTidur) { this.durasiTidur.set(durasiTidur); }
    
    public String getTingkatStres() { return tingkatStres.get(); }
    public void setTingkatStres(String tingkatStres) { this.tingkatStres.set(tingkatStres); }
}