package hospital;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDAO dao = new PatientDAO();

        while (true) {

            System.out.println("\nHospital Management System");
            System.out.println("1 Add Patient");
            System.out.println("2 View Patients");
            System.out.println("3 Delete Patient");
            System.out.println("4 Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {

                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Disease: ");
                String disease = sc.nextLine();

                Patient p = new Patient(id, name, age, disease);

                dao.addPatient(p);
            }

            else if (ch == 2) {
                dao.viewPatient();
            }

            else if (ch == 3) {

                System.out.print("Enter ID to Delete: ");
                int id = sc.nextInt();

                dao.deletePatient(id);
            }

            else if (ch == 4) {
                System.out.println("Program Ended");
                break;
            }

            else {
                System.out.println("Invalid Choice");
            }
        }
    }
}