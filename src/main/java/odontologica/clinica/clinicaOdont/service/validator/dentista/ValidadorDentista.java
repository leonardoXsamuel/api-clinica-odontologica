package odontologica.clinica.clinicaOdont.service.validator.dentista;

import odontologica.clinica.clinicaOdont.dto.dentista.DentistaCreateDTO;
import odontologica.clinica.clinicaOdont.dto.dentista.DentistaUpdateDTO;
import odontologica.clinica.clinicaOdont.exceptions.dentista.DentistaAlreadsExistsException;
import odontologica.clinica.clinicaOdont.repository.DentistaRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidadorDentista {

    private final DentistaRepository dentistaRepository;

    public ValidadorDentista(DentistaRepository dentistaRepository) {
        this.dentistaRepository = dentistaRepository;
    }

    public void validaDentistaUpdate(Long id, DentistaUpdateDTO dto) {

        if (dto.cro() != null && dentistaRepository.existsByCroAndIdNot(dto.cro(), id)) {
            throw new DentistaAlreadsExistsException("Este CRO já está cadastrado para outro dentista.");
        }

        if (dto.email() != null && dentistaRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new DentistaAlreadsExistsException("Este Email já está cadastrado para outro dentista.");
        }

        if (dto.telefone() != null && dentistaRepository.existsByTelefoneAndIdNot(dto.telefone(), id)) {
            throw new DentistaAlreadsExistsException("Este TELEFONE já está cadastrado para outro dentista.");
        }
    }

    public void validaDentistaCreate(DentistaCreateDTO dto) {

        if (dentistaRepository.existsByCro(dto.cro())) {
            throw new DentistaAlreadsExistsException("Este CRO já está cadastrado para outro dentista.");
        }

        if (dentistaRepository.existsByEmail(dto.email())) {
            throw new DentistaAlreadsExistsException("Este Email já está cadastrado para outro dentista.");
        }

        if (dentistaRepository.existsByTelefone(dto.telefone())) {
            throw new DentistaAlreadsExistsException("Este TELEFONE já está cadastrado para outro dentista.");
        }
    }

}
