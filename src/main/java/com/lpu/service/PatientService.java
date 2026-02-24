package com.lpu.service;

import com.lpu.entity.MedicalRecord;
import com.lpu.entity.Patient;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class PatientService {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();

        try {

            /* =========================
               1. PERSIST OPERATION
               ========================= */
            em.getTransaction().begin();

            MedicalRecord record = new MedicalRecord();
            record.setRecordDate(LocalDate.now());
            record.setDiagnosis("Flu");
            record.setNotes("Rest 3 days");

            Patient patient = new Patient();
            patient.setName("Ravi");
            patient.setPhone("9999999999");
            patient.setBloodGroup("O+");
            patient.setDob(LocalDate.of(2000, 5, 10));

            patient.setMedicalRecord(record);

            em.persist(patient);   // Cascade will save MedicalRecord also

            em.getTransaction().commit();

            System.out.println("✅ Patient saved with Medical Record");


            /* =========================
               2. READ OPERATION
               ========================= */
            Patient savedPatient = em.find(Patient.class, 1);

            if (savedPatient != null) {
                System.out.println("\n Patient Details");
                System.out.println("Name: " + savedPatient.getName());
                System.out.println("Diagnosis: " +
                        savedPatient.getMedicalRecord().getDiagnosis());
            }


            /* =========================
               3. UPDATE OPERATION
               ========================= */
            em.getTransaction().begin();

            Patient updatePatient = em.find(Patient.class, 1);

            if (updatePatient != null) {
                updatePatient.getMedicalRecord()
                        .setNotes("Updated: Follow-up required");
                System.out.println("\n Medical record updated");
            }

            em.getTransaction().commit();


            /* =========================
               4. DELETE OPERATION
               ========================= */
            em.getTransaction().begin();

            Patient deletePatient = em.find(Patient.class, 2);

            if (deletePatient != null) {
                em.remove(deletePatient);   // Cascade delete MedicalRecord
                System.out.println("\n Patient deleted successfully");
            }

            em.getTransaction().commit();

        } finally {
            em.close();
            emf.close();
        }
    }
}