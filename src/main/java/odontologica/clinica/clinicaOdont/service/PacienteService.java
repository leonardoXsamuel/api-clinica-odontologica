package odontologica.clinica.clinicaOdont.service;

import jakarta.transaction.Transactional;
import odontologica.clinica.clinicaOdont.dto.paciente.PacienteCreateDTO;
import odontologica.clinica.clinicaOdont.dto.paciente.PacienteResponseDTO;
import odontologica.clinica.clinicaOdont.dto.paciente.PacienteUpdateDTO;
import odontologica.clinica.clinicaOdont.exceptions.ResourceNotFoundException;
import odontologica.clinica.clinicaOdont.exceptions.paciente.PacienteAlreadsExistsException;
import odontologica.clinica.clinicaOdont.model.Paciente;
import odontologica.clinica.clinicaOdont.repository.PacienteRepository;
import odontologica.clinica.clinicaOdont.service.validator.paciente.AtualizarAtributosPaciente;
import odontologica.clinica.clinicaOdont.service.validator.paciente.ValidadorPaciente;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    private final ValidadorPaciente validadorPaciente;
    private final AtualizarAtributosPaciente atualizarAtributosPaciente;

    public PacienteService(PacienteRepository pacienteRepository, ValidadorPaciente validadorPaciente, AtualizarAtributosPaciente atualizarAtributosPaciente) {
        this.pacienteRepository = pacienteRepository;
        this.validadorPaciente = validadorPaciente;
        this.atualizarAtributosPaciente = atualizarAtributosPaciente;
    }

    public List<PacienteResponseDTO> getPacientes() {
        List<Paciente> pacienteList = pacienteRepository.findAll();

        if (pacienteList.isEmpty()) {
            throw new ResourceNotFoundException("Não há pacientes registrados no banco de dados.");
        }

        return pacienteList
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public PacienteResponseDTO getPacienteById(Long id) {

        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não localizado."));

        return new PacienteResponseDTO(paciente);
    }

    public List<PacienteResponseDTO> getPacienteByNome(String nome) {

        List<Paciente> pacientes = pacienteRepository.findByNomeContainingIgnoreCase(nome);

        if (pacientes.isEmpty()) {
            throw new ResourceNotFoundException("Paciente não localizado.");
        }

        return pacientes.stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    public PacienteResponseDTO getPacienteByCPF(String cpf) {
        Paciente paciente = pacienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não localizado."));

        return new PacienteResponseDTO(paciente);
    }

    public PacienteResponseDTO getPacienteByTelefone(String telefone) {
        Paciente paciente = pacienteRepository.findByTelefone(telefone)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente não localizado."));

        return new PacienteResponseDTO(paciente);
    }

    public PacienteResponseDTO createPaciente(PacienteCreateDTO dto) {
        Paciente p = new Paciente(dto);

        validadorPaciente.validaPacienteCreate(dto);

        pacienteRepository.save(p);
        return new PacienteResponseDTO(p);
    }

    public List<PacienteResponseDTO> createPacientes(List<PacienteCreateDTO> dtoList) {

        List<String> cpfsEntrada = dtoList.stream()
                .map(PacienteCreateDTO::cpf)
                .toList();

        List<Paciente> pacientesExistentes = pacienteRepository.findByCpfIn(cpfsEntrada);

        if (!pacientesExistentes.isEmpty()) {
            String cpfsConflito = pacientesExistentes.stream()
                    .map(Paciente::getCpf)
                    .collect(Collectors.joining(", "));
            throw new PacienteAlreadsExistsException("Os seguintes CPFs já estão cadastrados: " + cpfsConflito);
        }

        List<Paciente> pacientes = dtoList.stream()
                .map(Paciente::new)
                .toList();

        return pacienteRepository.saveAll(pacientes)
                .stream()
                .map(PacienteResponseDTO::new)
                .toList();
    }

    @Transactional
    public PacienteResponseDTO updatePacienteById(Long id, PacienteUpdateDTO dto) {
        Paciente antigoPaciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("O ID requerido não foi localizado"));

        validadorPaciente.validaPacienteUpdate(id, dto);
        atualizarAtributosPaciente.atualizarAtributos(antigoPaciente, dto);

        Paciente paciente = pacienteRepository.save(antigoPaciente);
        return new PacienteResponseDTO(paciente);
    }

    public PacienteResponseDTO updatePacienteByCPF(String cpf, PacienteUpdateDTO dto) {
        Paciente antigoPaciente = pacienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new ResourceNotFoundException("O CPF requerido não foi localizado"));

        atualizarAtributosPaciente.atualizarAtributos(antigoPaciente, dto);

        Paciente paciente = pacienteRepository.save(antigoPaciente);
        return new PacienteResponseDTO(paciente);
    }

    @Transactional
    public void deletePacienteById(Long id) {
        pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("O ID requerido não foi localizado"));

        pacienteRepository.deleteById(id);
    }

    @Transactional
    public void deletePacienteByCPF(String CPF) {
        pacienteRepository.findByCpf(CPF)
                .orElseThrow(() -> new ResourceNotFoundException("O CPF requerido não foi localizado"));

        pacienteRepository.deleteByNome(CPF);
    }

}
