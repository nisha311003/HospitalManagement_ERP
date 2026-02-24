package com.lpu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.Period;

@Entity
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String medicines;
    private String dosage;
    private LocalDate issuedDate;

    public Prescription() {
    }

    public Prescription(long id, String medicines, String dosage, LocalDate issuedDate) {
        this.id = id;
        this.medicines = medicines;
        this.dosage = dosage;
        this.issuedDate = issuedDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMedicines() {
        return medicines;
    }

    public void setMedicines(String medicines) {
        this.medicines = medicines;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public LocalDate getIssuedDate() {
        return issuedDate;
    }

    public void setIssuedDate(LocalDate issuedDate) {
        this.issuedDate = issuedDate;
    }
    public boolean isActive(){
        if (issuedDate == null) {
            return false;
        }

        LocalDate today = LocalDate.now();
        Period period = Period.between(issuedDate, today);

        return period.getDays() <= 30 && period.getMonths() == 0 && period.getYears() == 0;
    }
}
