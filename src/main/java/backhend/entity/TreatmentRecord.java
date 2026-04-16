package backhend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "treatment_records")
public class TreatmentRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String treatmentType;

    private String productName;

    private String amount;

    private String note;

    @Column(name = "applied_at")
    private LocalDateTime appliedAt;

    @ManyToOne
    @JoinColumn(name = "greenhouse_id", nullable = false)
    private Greenhouse greenhouse;

    public TreatmentRecord() {
    }

    public TreatmentRecord(Long id, String treatmentType, String productName, String amount, String note, LocalDateTime appliedAt, Greenhouse greenhouse) {
        this.id = id;
        this.treatmentType = treatmentType;
        this.productName = productName;
        this.amount = amount;
        this.note = note;
        this.appliedAt = appliedAt;
        this.greenhouse = greenhouse;
    }

    public Long getId() {
        return id;
    }

    public String getTreatmentType() {
        return treatmentType;
    }

    public String getProductName() {
        return productName;
    }

    public String getAmount() {
        return amount;
    }

    public String getNote() {
        return note;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public Greenhouse getGreenhouse() {
        return greenhouse;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTreatmentType(String treatmentType) {
        this.treatmentType = treatmentType;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }

    public void setGreenhouse(Greenhouse greenhouse) {
        this.greenhouse = greenhouse;
    }
}