package backhend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "crop_plans")
public class CropPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "crop_name", nullable = false)
    private String cropName;

    @Column(name = "planting_date", nullable = false)
    private LocalDate plantingDate;

    @Column(name = "harvest_date")
    private LocalDate harvestDate;

    private String notes;

    @ManyToOne
    @JoinColumn(name = "greenhouse_id", nullable = false)
    private Greenhouse greenhouse;

    public CropPlan() {
    }

    public CropPlan(Long id, String cropName, LocalDate plantingDate, LocalDate harvestDate, String notes, Greenhouse greenhouse) {
        this.id = id;
        this.cropName = cropName;
        this.plantingDate = plantingDate;
        this.harvestDate = harvestDate;
        this.notes = notes;
        this.greenhouse = greenhouse;
    }

    public Long getId() {
        return id;
    }

    public String getCropName() {
        return cropName;
    }

    public LocalDate getPlantingDate() {
        return plantingDate;
    }

    public LocalDate getHarvestDate() {
        return harvestDate;
    }

    public String getNotes() {
        return notes;
    }

    public Greenhouse getGreenhouse() {
        return greenhouse;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public void setPlantingDate(LocalDate plantingDate) {
        this.plantingDate = plantingDate;
    }

    public void setHarvestDate(LocalDate harvestDate) {
        this.harvestDate = harvestDate;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setGreenhouse(Greenhouse greenhouse) {
        this.greenhouse = greenhouse;
    }
}