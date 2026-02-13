package odontologica.clinica.clinicaOdont.service;

import jakarta.transaction.Transactional;
import odontologica.clinica.clinicaOdont.dto.dentista.DentistaCreateDTO;
import odontologica.clinica.clinicaOdont.dto.dentista.DentistaResponseDTO;
import odontologica.clinica.clinicaOdont.dto.dentista.DentistaUpdateDTO;
import odontologica.clinica.clinicaOdont.exceptions.ResourceNotFoundException;
import odontologica.clinica.clinicaOdont.model.Dentista;
import odontologica.clinica.clinicaOdont.model.enums.Especialidade;
import odontologica.clinica.clinicaOdont.repository.DentistaRepository;
import jakarta.validation.constraints.NotNull;
import odontologica.clinica.clinicaOdont.service.validator.dentista.AtualizarAtributosDentista;
import odontologica.clinica.clinicaOdont.service.validator.dentista.ValidadorDentista;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DentistaService {

    private final DentistaRepository dentistaRepository;
    private final ValidadorDentista validadorDentista;
    private final AtualizarAtributosDentista atualizarAtributosDentista;

    public DentistaService(DentistaRepository dentistaRepository, ValidadorDentista validadorDentista, AtualizarAtributosDentista atualizarAtributosDentista) {
        this.dentistaRepository = dentistaRepository;
        this.validadorDentista = validadorDentista;
        this.atualizarAtributosDentista = atualizarAtributosDentista;
    }

    public List<DentistaResponseDTO> getDentistas() {

        List<Dentista> dentistaList = dentistaRepository.findAll();

        if (dentistaList.isEmpty()) {
            throw new ResourceNotFoundException("Não existe nenhum registro de dentistas no Banco de Dados.");
        }

        return dentistaList.stream()
                .map(dto -> new DentistaResponseDTO(dto))
                .toList();
    }

    public DentistaResponseDTO getDentistaById(Long id) {
        Dentista dentista = dentistaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dentista não localizado."));

        return new DentistaResponseDTO(dentista);
    }

    public List<DentistaResponseDTO> getDentistaByNome(String nome) {

        List<Dentista> listaDentistas = dentistaRepository.findByNomeContainingIgnoreCase(nome);

        if (listaDentistas.isEmpty()) {
            throw new ResourceNotFoundException("Dentista não localizado. O NOME requerido não existe");
        }

        return listaDentistas.stream()
                .map(DentistaResponseDTO::new)
                .toList();
    }

    public DentistaResponseDTO getDentistaByCro(String cro) {

        Dentista dentista = dentistaRepository.findByCro(cro)
                .orElseThrow(() -> new ResourceNotFoundException("Dentista não localizado. O CRO " + cro + " não foi localizado em nossa base de dados."));

        return new DentistaResponseDTO(dentista);

    }

    public List<DentistaResponseDTO> getDentistaByEspecialidade(Especialidade especialidade) {

        Optional<Dentista> listaDentistas = dentistaRepository.findByEspecialidade(especialidade);

        if (listaDentistas.isEmpty()) {
            throw new ResourceNotFoundException("Nenhum dentista foi localizado.");
        }

        return listaDentistas.stream()
                .map(DentistaResponseDTO::new)
                .toList();
    }

    public DentistaResponseDTO createDentista(DentistaCreateDTO dto) {

        validadorDentista.validaDentistaCreate(dto);

        Dentista dentista = new Dentista(dto);
        dentistaRepository.save(dentista);
        return new DentistaResponseDTO(dentista);
    }

    public List<DentistaResponseDTO> createDentistas(List<DentistaCreateDTO> dtosList) {

        for (DentistaCreateDTO dto : dtosList) {
            validadorDentista.validaDentistaCreate(dto);
        }

        List<Dentista> dentistaList = dtosList.stream()
                .map(Dentista::new)
                .toList();

        return dentistaRepository.saveAll(dentistaList).stream()
                .map(DentistaResponseDTO::new)
                .toList();
    }

    @Transactional
    public DentistaResponseDTO updateDentistaById(Long id, DentistaUpdateDTO novoDentista) {

        Dentista antigoDentista = dentistaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ID não localizado. ID solicitado: " + id));

        validadorDentista.validaDentistaUpdate(id, novoDentista);
        atualizarAtributosDentista.atualizarAtributos(antigoDentista, novoDentista);

        Dentista dentista = dentistaRepository.save(antigoDentista);
        return new DentistaResponseDTO(dentista);
    }

    @Transactional
    public DentistaResponseDTO updateDentistaByCro(String cro, DentistaUpdateDTO novoDentista) {

        Dentista antigoDentista = dentistaRepository.findByCro(cro)
                .orElseThrow(() -> new ResourceNotFoundException("CRO não localizado. CRO solicitado: " + cro));

        validadorDentista.validaDentistaUpdate(antigoDentista.getId(), novoDentista);
        atualizarAtributosDentista.atualizarAtributos(antigoDentista, novoDentista);

        Dentista dentista = dentistaRepository.save(antigoDentista);
        return new DentistaResponseDTO(dentista);
    }

    @Transactional
    public void deleteDentistaById(Long id) {

        dentistaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("o ID requerido não foi localizado."));

        dentistaRepository.deleteById(id);
    }

    @Transactional
    public void deleteDentistaByEspecialidade(Especialidade especialidade) {
        dentistaRepository.findByEspecialidade(especialidade)
                .orElseThrow(() -> new ResourceNotFoundException("a especialidade solicitada não existe."));

        dentistaRepository.deleteByEspecialidade(especialidade);
    }

}
