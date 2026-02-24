package com.lpu.service;

import com.lpu.entity.Appointment;
import com.lpu.entity.Prescription;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AppointmentService {
    public static void main(String[] args){
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager em = entityManagerFactory.createEntityManager();

        em.getTransaction().begin();
        Prescription prescription = new Prescription();
        prescription.setMedicines("Paracetamol");
        prescription.setDosage("2 times in a day for 1 week");
        prescription.setIssuedDate(LocalDate.now());

        Appointment appt = new Appointment();
        appt.setAppointDate(LocalDateTime.now());
        appt.setStatus("COMPLETED");
        appt.setReason("Fever");
        appt.setPrescription(prescription);

        em.persist(appt);

        Appointment appt1 = new Appointment();
        appt1.setAppointDate(LocalDateTime.now());
        appt1.setStatus("COMPLETED");
        appt1.setReason("Fever");
        appt.setPrescription(null);
        em.persist(appt1);

        Appointment a1 = em.find(Appointment.class, 4);
        Appointment a2 = em.find(Appointment.class, 5);
        if(a1.getPrescription()!= null) {
            System.out.println(a1.getPrescription().getMedicines()+" "+ a1.getPrescription().getDosage());
        }
        em.getTransaction().commit();

        em.close();
    }
}
