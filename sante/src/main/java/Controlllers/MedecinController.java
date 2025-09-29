package Controlllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Entity.Medecin;
import Repository.MedecinRepository;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/api/medecins")

public class MedecinController {

@Autowired
    
   MedecinRepository repo;
	
	@GetMapping
	
	public List <Medecin> getAllmedecins(){
		
	List <Medecin> medecins = repo.findAll();
	return medecins;
	
    }
	
	@GetMapping("/{id}")
	
	public Medecin getMedecinById(@PathVariable long id) {
	      
		Medecin medecins = repo.findById(id).get();
		return medecins;
	}
	
	
	
	@PostMapping
	public void createMedecin(@RequestBody Medecin medecin ) {
		
		repo.save(medecin);
	}
	
	
	
	@PutMapping("/{id}")
	
	public ResponseEntity <Medecin> modifier (@PathVariable long id , @RequestBody Medecin medecindetail) {
		 return repo.findById(id).map(medecin->{
			 medecin.setNom(medecindetail.getNom());
			 medecin.setSpecialite(medecindetail.getSpecialite());
			 
			 
			 
			 
			 Medecin modifier= repo.save(medecin);
				
			 return  ResponseEntity.ok(modifier);
		 }) .orElseGet(() ->ResponseEntity.notFound().build());
	}
	
	@DeleteMapping ("/{id}") 
	
	public void supprimerMedecin(@PathVariable long id) {
		Medecin medecins = repo.findById(id).get();
		repo.delete(medecins);
	}

}
