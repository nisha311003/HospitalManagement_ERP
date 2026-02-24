package com.lpu.service;

import com.lpu.entity.Doctor;
import com.lpu.entity.Patient;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class DoctorPatientService {
    public static void main(String[] args){
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager em = entityManagerFactory.createEntityManager();

        em.getTransaction().begin();
        Patient p1 = new Patient();
        p1.setName("Ali");
        p1.setDob(LocalDate.of(2000, 10, 5));
        p1.setBloodGroup("A+");
        p1.setPhone("9999999000");

        Patient p2 = new Patient();
        p2.setName("Priya");
        p2.setDob(LocalDate.of(2000, 10, 5));
        p2.setBloodGroup("B+");
        p2.setPhone("9999999000");

        Patient p3 = new Patient();
        p3.setName("Raj");
        p3.setDob(LocalDate.of(2000, 10, 5));
        p3.setBloodGroup("O+");
        p3.setPhone("9999999000");


        Doctor d1 = new Doctor();
        d1.setName("Dr. Mehta");
        d1.setSpecialization("Cardiology");
        d1.setLicenseNo("C1");
        d1.addPatient(p1);
        d1.addPatient(p2);

        Doctor d2 = new Doctor();
        d2.setName("Dr. Singh");
        d2.setSpecialization("Neurology");
        d2.setLicenseNo("N1");
        d2.addPatient(p1);
        d2.addPatient(p3);

        em.persist(d1);
        em.persist(d2);

        em.getTransaction().commit();
        em.close();
    }
}
