package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Entity.Ordonnance;



public interface OrdonnanceRepository extends JpaRepository<Ordonnance, Long> {

}
