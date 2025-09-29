package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Entity.Medecin;

public interface MedecinRepository extends JpaRepository<Medecin, Long> {

}
