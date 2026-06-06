package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Registration implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private int memberId;
    private int activityId;
    private RegistrationStatus status;
    private LocalDateTime registrationDate;

    public Registration(int id, int memberId, int activityId, RegistrationStatus status) {
        this.id = id;
        this.memberId = memberId;
        this.activityId = activityId;
        this.status = status;
        this.registrationDate = LocalDateTime.now();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }
    public int getActivityId() { return activityId; }
    public void setActivityId(int activityId) { this.activityId = activityId; }
    public RegistrationStatus getStatus() { return status; }
    public void setStatus(RegistrationStatus status) { this.status = status; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
}