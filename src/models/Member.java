package models;
import java.time.LocalDate;
public class Member extends Person {
    private LocalDate joinDate;
    private String emergencyContact;
    public Member(String id, String name, String phone, String email, LocalDate joinDate, String emergencyContact) {
        super(id, name, phone, email);
        this.joinDate = joinDate;
        this.emergencyContact = emergencyContact;
    }
    public LocalDate getJoinDate() {
        return joinDate;
    }
    public String getEmergencyContact() {
        return emergencyContact;
    }
    public void setEmergencyContact(String emergencyContact) {
        if (emergencyContact == null || emergencyContact.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Emergency contact cannot be empty.");
        }
        this.emergencyContact = emergencyContact;
    }
    @Override
    public String getRoleDetails() {
        return "Gym Member | ID: " + getId() + " | Join Date: " + joinDate;
    }
}
