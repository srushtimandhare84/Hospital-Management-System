package main;

import java.util.List;
import java.util.Scanner;

import dao.PatientDAO;
import model.Patient;

public class Dashboard {

    public static void showMenu() {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {

            System.out.println("\n===== HOSPITAL DASHBOARD =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Logout");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    Patient p1 = new Patient();

                    System.out.print("Name: ");
                    p1.setName(sc.nextLine());

                    System.out.print("Age: ");
                    p1.setAge(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Gender: ");
                    p1.setGender(sc.nextLine());

                    System.out.print("Disease: ");
                    p1.setDisease(sc.nextLine());

                    dao.addPatient(p1);
                    break;

                case 2:
                    List<Patient> list = dao.getAllPatients();

                    for (Patient p : list) {
                        System.out.println(p.getId() + " | " + p.getName() + " | " + p.getAge() + " | " + p.getDisease());
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();

                    Patient sp = dao.searchPatient(sid);

                    if (sp != null)
                        System.out.println(sp.getName() + " " + sp.getDisease());
                    else
                        System.out.println("Not Found");
                    break;

                case 4:
                    Patient up = new Patient();

                    System.out.print("Enter ID: ");
                    up.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("New Name: ");
                    up.setName(sc.nextLine());

                    System.out.print("New Age: ");
                    up.setAge(sc.nextInt());
                    sc.nextLine();

                    System.out.print("New Gender: ");
                    up.setGender(sc.nextLine());

                    System.out.print("New Disease: ");
                    up.setDisease(sc.nextLine());

                    dao.updatePatient(up);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();

                    dao.deletePatient(did);
                    break;

                case 6:
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}