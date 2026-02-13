package odontologica.clinica.clinicaOdont.repository;

import odontologica.clinica.clinicaOdont.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByCpf(String cpf);

    Optional<Paciente> findByTelefone(String telefone);

    List<Paciente> findByNomeContainingIgnoreCase(String nome);

    List<Paciente> findByNome(String nome);

    void deleteByNome(String nome);

    List<Paciente> findByCpfIn(List<String> cpfs);

    boolean existsByTelefoneAndIdNot(String telefone, Long id);

    boolean existsByCpfAndIdNot(String cpf, Long id);

    boolean existsByEmailAndIdNot( String email, Long id);

    boolean existsByTelefone(String telefone);

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}
