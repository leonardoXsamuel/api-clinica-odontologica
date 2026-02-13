package odontologica.clinica.clinicaOdont.service.validator.paciente;

import odontologica.clinica.clinicaOdont.dto.paciente.PacienteCreateDTO;
import odontologica.clinica.clinicaOdont.dto.paciente.PacienteUpdateDTO;
import odontologica.clinica.clinicaOdont.exceptions.paciente.PacienteAlreadsExistsException;
import odontologica.clinica.clinicaOdont.repository.PacienteRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidadorPaciente {

    private final PacienteRepository pacienteRepository;

    public ValidadorPaciente(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public void validaPacienteUpdate(Long id, PacienteUpdateDTO dto) {

        if (dto.cpf() != null && pacienteRepository.existsByCpfAndIdNot(dto.cpf(), id)) {
            throw new PacienteAlreadsExistsException("Este CPF já está cadastrado para outro paciente.");
        }

        if (dto.email() != null && pacienteRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new PacienteAlreadsExistsException("Este Email já está cadastrado para outro paciente.");
        }

        if (dto.telefone() != null && pacienteRepository.existsByTelefoneAndIdNot(dto.telefone(), id)) {
            throw new PacienteAlreadsExistsException("Este telefone já está cadastrado para outro paciente.");
        }

    }

    public void validaPacienteCreate(PacienteCreateDTO dto) {

        if (pacienteRepository.existsByCpf(dto.cpf())) {
            throw new PacienteAlreadsExistsException("Este CPF já está cadastrado.");
        }

        if (pacienteRepository.existsByEmail(dto.email())) {
            throw new PacienteAlreadsExistsException("Este Email já está cadastrado.");
        }

        if (pacienteRepository.existsByTelefone(dto.telefone())) {
            throw new PacienteAlreadsExistsException("Este TELEFONE já está cadastrado.");
        }
    }
}
