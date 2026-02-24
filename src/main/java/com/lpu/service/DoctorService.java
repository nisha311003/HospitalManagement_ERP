package com.lpu.service;

import com.lpu.entity.Appointment;
import com.lpu.entity.Doctor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDateTime;

public class DoctorService {
    public static void main(String[] args){
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager em = entityManagerFactory.createEntityManager();

        em.getTransaction().begin();

        Doctor doctor = new Doctor();
        doctor.setName("Dr Suman");
        doctor.setSpecialization("Dermatology");
        doctor.setLicenseNo("D1");

        Appointment a1 = new Appointment();
        a1.setAppointDate(LocalDateTime.now());
        a1.setStatus("SCHEDULED");
        a1.setReason("Hair fall");

        Appointment a2 = new Appointment();
        a2.setAppointDate(LocalDateTime.now());
        a2.setStatus("SCHEDULED");
        a2.setReason("Skin Allergy");

        Appointment a3 = new Appointment();
        a3.setAppointDate(LocalDateTime.now());
        a3.setStatus("SCHEDULED");
        a3.setReason("Nail disease");

//        doctor.addAppointment(a1);
//        doctor.addAppointment(a2);
//        doctor.addAppointment(a3);
//
//        em.persist(doctor);
        Doctor d = em.find(Doctor.class, 5);
        for(Appointment a : d.getAppointments()){
            if(a.getStatus().equals("SCHEDULED"))
                a.setStatus("COMPELETED");
        }

        em.getTransaction().commit();
        em.close();
    }
}
