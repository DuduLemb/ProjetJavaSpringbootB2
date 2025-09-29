package Controlllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Entity.Ordonnance;
import Repository.OrdonnanceRepository;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/api/ordonnances")

public class OrdonnanceController {

	@Autowired
    
	   OrdonnanceRepository repo;
		
		@GetMapping
		
		public List <Ordonnance> getAllordonnances(){
			
		List <Ordonnance> ordonnances = repo.findAll();
		return ordonnances;
		
	    }
		
		@GetMapping("/{id}")
		
		public Ordonnance getOrdonnanceById(@PathVariable long id) {
		      
			Ordonnance ordonnances = repo.findById(id).get();
			return ordonnances;
		}
		
		
		
		@PostMapping
		public void createOrdonnance(@RequestBody Ordonnance ordonnance ) {
			
			repo.save(ordonnance);
		}
		
		
		
		@PutMapping("/{id}")
		
		public ResponseEntity <Ordonnance> modifier (@PathVariable long id , @RequestBody Ordonnance ordonnancedetail) {
			 return repo.findById(id).map(ordonnance->{
				 ordonnance.setPatient(ordonnancedetail.getPatient());
				 ordonnance.setMedecin(ordonnancedetail.getMedecin());
				 ordonnance.setDate(ordonnancedetail.getDate());
				 ordonnance.setDetails(ordonnancedetail.getDetails());
				 
				 
				 
				 
				 Ordonnance modifier= repo.save(ordonnance);
					
				 return  ResponseEntity.ok(modifier);
			 }) .orElseGet(() ->ResponseEntity.notFound().build());
		}
		
		@DeleteMapping ("/{id}") 
		
		public void supprimerOrdonnance(@PathVariable long id) {
			Ordonnance ordonnances = repo.findById(id).get();
			repo.delete(ordonnances);
		}
}
