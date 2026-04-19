package main;

import java.util.List;

import dao.PatientDAO;
import model.Patient;

public class TestApp {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();

        List<Patient> list = dao.getAllPatients();

        System.out.println("===== PATIENT LIST =====");

        if (list.isEmpty()) {
            System.out.println("No patients found in database.");
        } else {

            for (Patient p : list) {

                System.out.println(
                    "Name: " + p.getName() +
                    " | Age: " + p.getAge() +
                    " | Gender: " + p.getGender() +
                    " | Disease: " + p.getDisease()
                );
            }
        }
    }
}