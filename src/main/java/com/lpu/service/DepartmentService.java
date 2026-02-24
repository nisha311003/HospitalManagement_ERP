package com.lpu.service;

import com.lpu.entity.Department;
import com.lpu.entity.Doctor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class DepartmentService {
    public static void main(String[] args){

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager em = entityManagerFactory.createEntityManager();

        em.getTransaction().begin();

        // -----------------------------------
        // CREATE
        // -----------------------------------
        Doctor d1 = new Doctor();
        d1.setName("Dr. Anirudh");
        d1.setSpecialization("cardiology");
        d1.setLicenseNo("A1");

        Doctor d2 = new Doctor();
        d2.setName("Dr. Jay Prakash");
        d2.setSpecialization("cardiology");
        d2.setLicenseNo("A2");

        Department cardiology = new Department();
        cardiology.setName("cardiology");
        cardiology.setLocation("Room no 32");
        cardiology.setHeadDoctorName("Dr. Anirudh");
        cardiology.addDoctors(d1);
        cardiology.addDoctors(d2);

        Doctor d3 = new Doctor();
        d3.setName("Dr. Anjali");
        d3.setSpecialization("neurology");
        d3.setLicenseNo("B1");

        Doctor d4 = new Doctor();
        d4.setName("Dr. Prabha");
        d4.setSpecialization("neurology");
        d4.setLicenseNo("B2");

        Department neurology = new Department();
        neurology.setName("neurology");
        neurology.setLocation("Room no 40");
        neurology.setHeadDoctorName("Dr. Anjali");
        neurology.addDoctors(d3);
        neurology.addDoctors(d4);

        em.persist(cardiology);
        em.persist(neurology);

        //------------------------------------
        //READ
        //------------------------------------

        Department department = em.find(Department.class, 1);
        System.out.println("List of doctors in department "+department.getName());
        List<Doctor> doctors = department.getDoctors();
        for(Doctor doc: doctors){
            System.out.println(doc.getName());
        }
        Doctor doctor = em.find(Doctor.class, 1);
        System.out.println("Doctor "+ doctor.getName());
        System.out.println(doctor.getDepartment().getName());

        //--------------------------------------
        //UPDATE
        //--------------------------------------

        Doctor doc = em.find(Doctor.class, 2);

        Department card = em.find(Department.class, 1);
        Department neuro = em.find(Department.class, 2);

        card.removeDoctor(doc);
        neuro.addDoctors(doc);
        System.out.println("Doctor "+ doc.getName()+" transfer from cardiology to neurology");

        em.getTransaction().commit();
        em.close();
    }
}
