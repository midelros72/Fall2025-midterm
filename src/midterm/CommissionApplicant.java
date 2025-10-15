package midterm;

//CommissionApplicant class extends Applicant class
//Calculates salary based on gross sales and commission rate

public class CommissionApplicant extends Applicant {
 private double grossSales;
 private double commissionRate;

 // Constructor
 public CommissionApplicant(String firstName, String lastName, String socialInsuranceNumber,
                            double grossSales, double commissionRate) {
     super(firstName, lastName, socialInsuranceNumber);
     setGrossSales(grossSales);
     setCommissionRate(commissionRate);
 }

 // Getters and Setters with validation
 public double getGrossSales() {
     return grossSales;
 }

 public void setGrossSales(double grossSales) {
     if (grossSales < 0) {
         throw new IllegalArgumentException("Gross sales cannot be negative");
     }
     this.grossSales = grossSales;
 }

 public double getCommissionRate() {
     return commissionRate;
 }

 public void setCommissionRate(double commissionRate) {
     if (commissionRate <= 0 || commissionRate > 1) {
         throw new IllegalArgumentException("Commission rate must be between 0 and 1");
     }
     this.commissionRate = commissionRate;
 }

 // Override earnings method
 @Override
 public double earnings() {
     return grossSales * commissionRate;
 }

 // toString() method
 @Override
 public String toString() {
     return String.format("%s%nType: Commission Applicant%nGross Sales: $%.2f%nCommission Rate: %.2f%nEarnings: $%.2f%n",
             super.toString(), grossSales, commissionRate, earnings());
 }
}

