package midterm;

//HourlyApplicant class extends Applicant class
//Calculates salary based on hourly wage and hours worked

public class HourlyApplicant extends Applicant {
 private double wage;
 private double hours;

 // Constructor
 public HourlyApplicant(String firstName, String lastName, String socialInsuranceNumber, double wage, double hours) {
     super(firstName, lastName, socialInsuranceNumber);
     setWage(wage);
     setHours(hours);
 }

 // Getters and Setters with validation
 public double getWage() {
     return wage;
 }

 public void setWage(double wage) {
     if (wage <= 0) {
         throw new IllegalArgumentException("Wage must be greater than 0");
     }
     this.wage = wage;
 }

 public double getHours() {
     return hours;
 }

 public void setHours(double hours) {
     if (hours < 0 || hours > 168) { // 168 = 24 hours * 7 days
         throw new IllegalArgumentException("Hours must be between 0 and 168");
     }
     this.hours = hours;
 }

 // Override earnings method
 @Override
 public double earnings() {
     // Standard pay up to 40 hours, overtime 1.5x after 40
     if (hours <= 40) {
         return wage * hours;
     } else {
         return (40 * wage) + ((hours - 40) * wage * 1.5);
     }
 }

 // toString() method
 @Override
 public String toString() {
     return String.format("%s%nType: Hourly Applicant%nWage: $%.2f%nHours: %.2f%nEarnings: $%.2f%n",
             super.toString(), wage, hours, earnings());
 }
}

