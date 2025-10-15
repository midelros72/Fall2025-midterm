package midterm;

//Abstract superclass Applicant class
//Contains common fields and an abstract earnings() method

public abstract class Applicant {
 private String firstName;
 private String lastName;
 private String socialInsuranceNumber;

 // Constructor with validation
 public Applicant(String firstName, String lastName, String socialInsuranceNumber) {
     setFirstName(firstName);
     setLastName(lastName);
     setSocialInsuranceNumber(socialInsuranceNumber);
 }

 // Getters and Setters with basic validation
 public String getFirstName() {
     return firstName;
 }

 public void setFirstName(String firstName) {
     if (firstName == null || firstName.trim().isEmpty()) {
         throw new IllegalArgumentException("First name cannot be empty");
     }
     this.firstName = firstName;
 }

 public String getLastName() {
     return lastName;
 }

 public void setLastName(String lastName) {
     if (lastName == null || lastName.trim().isEmpty()) {
         throw new IllegalArgumentException("Last name cannot be empty");
     }
     this.lastName = lastName;
 }

 public String getSocialInsuranceNumber() {
     return socialInsuranceNumber;
 }

 public void setSocialInsuranceNumber(String socialInsuranceNumber) {
     if (socialInsuranceNumber == null || socialInsuranceNumber.trim().isEmpty()) {
         throw new IllegalArgumentException("Social Insurance Number cannot be empty");
     }
     this.socialInsuranceNumber = socialInsuranceNumber;
 }

 // Abstract method to be implemented in subclasses
 public abstract double earnings();

 // toString() method
 @Override
 public String toString() {
     return String.format("Name: %s %s%nSIN: %s", firstName, lastName, socialInsuranceNumber);
 }
}
