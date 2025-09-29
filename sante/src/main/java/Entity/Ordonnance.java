package Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.Date;
@Entity
@Table(name = "ordonnances")
public class Ordonnance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    private Patient patient;


    @ManyToOne
    private Medecin medecin;
    
    @Column(name = "date")
    private Date date;
    
    @Column(name = "details")
    private String details;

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

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Ordonnance() {
    }

    public Ordonnance(Long id, Patient patient, Medecin medecin, Date date, String details) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.date = date;
        this.details = details;
    }

	@Override
	public String toString() {
		return "Ordonnance [id=" + id + ", patient=" + patient + ", medecin=" + medecin + ", date=" + date
				+ ", details=" + details + "]";
	}
    
    
}
