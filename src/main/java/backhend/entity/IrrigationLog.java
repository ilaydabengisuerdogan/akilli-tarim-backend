package backhend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "irrigation_logs")
public class IrrigationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "ended_at")
    private LocalDateTime endedAt;

    private String status;

    @Column(name = "triggered_by")
    private String triggeredBy;

    private String note;

    @ManyToOne
    @JoinColumn(name = "greenhouse_id", nullable = false)
    private Greenhouse greenhouse;

    public IrrigationLog() {
    }

    public IrrigationLog(Long id, LocalDateTime startedAt, LocalDateTime endedAt, String status, String triggeredBy, String note, Greenhouse greenhouse) {
        this.id = id;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.status = status;
        this.triggeredBy = triggeredBy;
        this.note = note;
        this.greenhouse = greenhouse;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public String getStatus() {
        return status;
    }

    public String getTriggeredBy() {
        return triggeredBy;
    }

    public String getNote() {
        return note;
    }

    public Greenhouse getGreenhouse() {
        return greenhouse;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTriggeredBy(String triggeredBy) {
        this.triggeredBy = triggeredBy;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setGreenhouse(Greenhouse greenhouse) {
        this.greenhouse = greenhouse;
    }
}