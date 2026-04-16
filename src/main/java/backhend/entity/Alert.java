package backhend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String alertType;

    private String message;

    private String level;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "greenhouse_id", nullable = false)
    private Greenhouse greenhouse;

    public Alert() {
    }

    public Alert(Long id, String alertType, String message, String level, LocalDateTime createdAt, Greenhouse greenhouse) {
        this.id = id;
        this.alertType = alertType;
        this.message = message;
        this.level = level;
        this.createdAt = createdAt;
        this.greenhouse = greenhouse;
    }

    public Long getId() {
        return id;
    }

    public String getAlertType() {
        return alertType;
    }

    public String getMessage() {
        return message;
    }

    public String getLevel() {
        return level;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Greenhouse getGreenhouse() {
        return greenhouse;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setGreenhouse(Greenhouse greenhouse) {
        this.greenhouse = greenhouse;
    }
}