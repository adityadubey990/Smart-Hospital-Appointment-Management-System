package hospital;
import hospital.service.AnalyticsService;
import hospital.service.AppointmentService;
import hospital.service.DoctorService;
import hospital.service.PatientService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        int choice;

        do {

            System.out.println();
            System.out.println("=====================================");
            System.out.println("   HOSPITAL APPOINTMENT MANAGEMENT");
            System.out.println("=====================================");
            System.out.println();
            System.out.println("1. Display All Doctors");
            System.out.println("2. Search Doctor By Specialization");
            System.out.println("3. Search Patient By ID");
            System.out.println("4. Book Appointment");
            System.out.println("5. Display All Appointments");
            System.out.println("6. Search Appointment By ID");
            System.out.println("7. Cancel Appointment");
            System.out.println("8. Display Today's Appointments");
            System.out.println("9. Generate Hospital Report");
            System.out.println("10. Generate Async Report");
            System.out.println("11. Exit");
            System.out.println();

            System.out.print("Enter Your Choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    doctorService.displayAllDoctors();
                    break;

                case 2:
                    System.out.print("Enter specialization: ");
                    String specialization = scanner.nextLine();

                    doctorService.searchBySpecialization(
                            specialization
                    );
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int patientId = scanner.nextInt();

                    patientService.searchPatientById(patientId);
                    break;

                case 4:
                    System.out.println();
                    System.out.println("========== BOOK APPOINTMENT ==========");

                    System.out.print("Enter Patient ID: ");
                    int bookPatientId = scanner.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int doctorId = scanner.nextInt();

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = scanner.next();

                    System.out.print("Enter Time (HH:MM): ");
                    String time = scanner.next();

                    appointmentService.bookAppointment(
                            bookPatientId,
                            doctorId,
                            java.time.LocalDate.parse(date),
                            java.time.LocalTime.parse(time)
                    );
                    break;

                case 5:
                    appointmentService.displayAllAppointments();
                    break;

                case 6:
                    System.out.print("Enter Appointment ID: ");
                    int appointmentId = scanner.nextInt();

                    appointmentService.searchAppointmentById(
                            appointmentId
                    );
                    break;

                case 7:
                    System.out.print("Enter Appointment ID: ");
                    int cancelId = scanner.nextInt();

                    appointmentService.cancelAppointment(cancelId);
                    break;

                case 8:
                    appointmentService.displayTodaysAppointments();
                    break;

                case 9:
                 
                   analyticsService.generateHospitalReport();
                    break;
                    // We will connect AnalyticsService here.
                    

                case 10:
                    System.out.println();
                    System.out.println("Async Report");
                    // We will connect asynchronous reporting here.
                    break;

                case 11:
                    System.out.println();
                    System.out.println("Thank you for using Hospital Appointment Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1-11.");
            }

        } while (choice != 11);

        scanner.close();
    }
}