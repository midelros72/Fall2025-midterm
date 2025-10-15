package midterm;

//Driver class for testing the different types of Applicant

public class ApplicantDriver {
 public static void main(String[] args) {
     // Create 3 HourlyApplicant objects
     HourlyApplicant h1 = new HourlyApplicant("John", "Smith", "123-456-789", 20.0, 35);
     HourlyApplicant h2 = new HourlyApplicant("Jane", "Doe", "987-654-321", 25.0, 42);
     HourlyApplicant h3 = new HourlyApplicant("Alex", "Brown", "555-222-111", 18.5, 50);

     // Create 3 CommissionApplicant objects
     CommissionApplicant c1 = new CommissionApplicant("Emma", "White", "444-333-222", 10000, 0.10);
     CommissionApplicant c2 = new CommissionApplicant("Liam", "Green", "777-888-999", 5000, 0.15);
     CommissionApplicant c3 = new CommissionApplicant("Olivia", "Black", "666-111-000", 12000, 0.12);

     // Display information for Hourly Applicants
     System.out.println("===== Hourly Applicants =====");
     System.out.println(h1);
     System.out.println(h2);
     System.out.println(h3);
     // Display information for Commission Applicants
     System.out.println("===== Commission Applicants =====");
     System.out.println(c1);
     System.out.println(c2);
     System.out.println(c3);
 }
}

