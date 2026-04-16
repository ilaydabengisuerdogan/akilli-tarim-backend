package backhend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sensors")
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "greenhouse_id", nullable = false)
    private Greenhouse greenhouse;

    @Column(name = "sensor_type", nullable = false)
    private String sensorType;

    @Column(name = "sensor_name")
    private String sensorName;

    @Column(name = "status")
    private String status = "ACTIVE";

    public Sensor() {
    }

    public Sensor(Long id, Greenhouse greenhouse, String sensorType, String sensorName, String status) {
        this.id = id;
        this.greenhouse = greenhouse;
        this.sensorType = sensorType;
        this.sensorName = sensorName;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Greenhouse getGreenhouse() {
        return greenhouse;
    }

    public void setGreenhouse(Greenhouse greenhouse) {
        this.greenhouse = greenhouse;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getSensorName() {
        return sensorName;
    }

    public void setSensorName(String sensorName) {
        this.sensorName = sensorName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
