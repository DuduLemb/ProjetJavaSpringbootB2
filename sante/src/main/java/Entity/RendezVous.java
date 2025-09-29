package Entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name= "rendezvous")

public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Medecin medecin;
    
    
    private LocalDateTime dateHeure;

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

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }

    public RendezVous() {
    }

    public RendezVous(Long id, Patient patient, Medecin medecin, LocalDateTime dateHeure) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.dateHeure = dateHeure;
    }

	@Override
	public String toString() {
		return "RendezVous [id=" + id + ", patient=" + patient + ", medecin=" + medecin + ", dateHeure=" + dateHeure
				+ "]";
	}
    
    
}
