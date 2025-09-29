package Entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Medicalhistory")
public class MedicalHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Patient patient;

    private String details;
    private Date date;

    public MedicalHistory() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public MedicalHistory(Long id, Patient patient, String details, Date date) {
        this.id = id;
        this.patient = patient;
        this.details = details;
        this.date = date;
    }

    @Override
    public String toString() {
        return "MedicalHistory{" +
                "id=" + id +
                ", patient=" + patient +
                ", details='" + details + '\'' +
                ", date=" + date +
                '}';
    }
}
