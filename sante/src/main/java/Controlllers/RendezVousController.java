package Controlllers;

import java.time.LocalDateTime;
import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Entity.RendezVous;
import Repository.RendezVousRepository;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/api/rendezvous")
public class RendezVousController {

@Autowired
    
    RendezVousRepository repo;
	
	@GetMapping
	
	public List <RendezVous> getAllRendezvous(){
		
	List <RendezVous> Rendezvous = repo.findAll();
	return Rendezvous;
	
    }
	
	@GetMapping("/{id}")
	
	public RendezVous getRendezVousById(@PathVariable long id) {
	      
		RendezVous Rendezvous = repo.findById(id).get();
		return Rendezvous;
	}
	
	
	@GetMapping("/notifications")
	public List<RendezVous> getUpcomingRendezVous() {
	    List<RendezVous> allRendezVous = repo.findAll();
	    LocalDateTime now = LocalDateTime.now();
	    LocalDateTime tomorrow = now.plusDays(1);

	    return allRendezVous.stream()
	        .filter(rdv -> rdv.getDateHeure().isAfter(now) && rdv.getDateHeure().isBefore(tomorrow))
	        .collect(Collectors.toList());
	}
	
	
	
	@PostMapping
	public void createRendezVous(@RequestBody RendezVous rendezvous ) {
		
		repo.save(rendezvous);
	}
	
	
	
	@PutMapping("/{id}")
	
	public ResponseEntity <RendezVous> modifier (@PathVariable long id , @RequestBody RendezVous rendezvousdetail) {
		 return repo.findById(id).map(rendezvous->{
			 rendezvous.setPatient(rendezvousdetail.getPatient());
			 rendezvous.setMedecin(rendezvousdetail.getMedecin());
			 rendezvous.setDateHeure(rendezvousdetail.getDateHeure());
			 
			 
			 
			 RendezVous  modifier= repo.save(rendezvous);
				
			 return  ResponseEntity.ok(modifier);
		 }) .orElseGet(() ->ResponseEntity.notFound().build());
	}
	
	@DeleteMapping ("/{id}") 
	
	public void supprimerRendezVous(@PathVariable long id) {
		RendezVous Rendezvous = repo.findById(id).get();
		repo.delete(Rendezvous);
	}
}
