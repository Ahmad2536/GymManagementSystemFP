package models;

import java.time.LocalDate;

public class Trainer extends Person {
    private String specialization;
    private double salary;
    public Trainer(String id, String name, String phone, String email, LocalDate joinDate, String emergencyContact) {
        super(id, name, phone, email);
        this.specialization = specialization;
        this.salary = salary;
    }
    public String getSpecialization() {
        return specialization;
    }
    public double getSalary() {
        return salary;
    }
    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be null or empty");

        }
        this.specialization = specialization;

    }
    public void setSalary(double salary) {
        if (salary <= 0) {
            throw new IllegalArgumentException("Salary cannot be negative");

        }
        this.salary = salary;
    }

    @Override
    public String getRoleDetails() {
        return " Trainer | Specialization: " + specialization + " | Salary: " + salary;
    }
}
