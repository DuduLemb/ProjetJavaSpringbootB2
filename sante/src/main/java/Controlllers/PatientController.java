package Controlllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



import Entity.Patient;
import Repository.PatientRepository;


@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/api/patients")

public class PatientController {

@Autowired
    
	PatientRepository repo;
	
	@GetMapping
	
	public List <Patient> getAllpatients(){
		
	List <Patient> Patients = repo.findAll();
	return Patients;
	
    }
	
	@GetMapping("/{id}")
	
	public Patient getPatientById(@PathVariable long id) {
	      
		Patient patients = repo.findById(id).get();
		return patients;
	}
	
	
	
	@PostMapping
	public void createPatient(@RequestBody Patient patient ) {
		
		repo.save(patient);
	}
	
	
	
	@PutMapping("/{id}")
	
	public ResponseEntity <Patient> modifier (@PathVariable long id , @RequestBody Patient patientdetail) {
		 return repo.findById(id).map(patient->{
			 patient.setNom(patientdetail.getNom());
			 patient.setPrenom(patientdetail.getPrenom());
			 patient.setDateDeNaissance(patientdetail.getDateDeNaissance());
			 
			 
			 
			  Patient modifier= repo.save(patient);
				
			 return  ResponseEntity.ok(modifier);
		 }) .orElseGet(() ->ResponseEntity.notFound().build());
	}
	
	@DeleteMapping ("/{id}") 
	
	public void supprimerPatient(@PathVariable long id) {
		Patient patients = repo.findById(id).get();
		repo.delete(patients);
	}
}
