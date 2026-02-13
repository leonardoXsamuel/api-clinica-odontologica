package odontologica.clinica.clinicaOdont.repository;

import odontologica.clinica.clinicaOdont.model.Dentista;
import odontologica.clinica.clinicaOdont.model.enums.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DentistaRepository extends JpaRepository<Dentista, Long> {
    Optional<Dentista> findByEspecialidade(Especialidade especialidade);

    List<Dentista> findByNomeContainingIgnoreCase(String nome);

    Optional<Dentista> findByCro(String cro);

    Optional<Dentista> findByNome(String nome);

    void deleteByNome(String nome);

    void deleteByEspecialidade(Especialidade especialidade);

    boolean existsByCroAndIdNot(String cro, Long id);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByTelefoneAndIdNot(String telefone, Long id);

    boolean existsByEmail(String email);

    boolean existsByTelefone(String telefone);

    boolean existsByCro(String cro);
}
