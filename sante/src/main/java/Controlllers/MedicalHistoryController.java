package Controlllers;

import Entity.MedicalHistory;
import Repository.MedicalHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/api/medical-history")
public class MedicalHistoryController {
    @Autowired
    private MedicalHistoryRepository medicalHistoryRepository;

    @GetMapping("/patient/{patientId}")
    public List<MedicalHistory> getHistoryByPatientId(@PathVariable Long patientId) {
        return medicalHistoryRepository.findByPatientId(patientId);
    }

    @PostMapping
    public MedicalHistory createHistory(@RequestBody MedicalHistory medicalHistory) {
        return medicalHistoryRepository.save(medicalHistory);
    }

    @DeleteMapping("/{id}")
    public void deleteHistory(@PathVariable Long id) {
        medicalHistoryRepository.deleteById(id);
    }
}
