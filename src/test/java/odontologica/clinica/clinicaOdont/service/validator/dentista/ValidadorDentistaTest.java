package odontologica.clinica.clinicaOdont.service.validator.dentista;

import odontologica.clinica.clinicaOdont.dto.dentista.DentistaCreateDTO;
import odontologica.clinica.clinicaOdont.dto.dentista.DentistaResponseDTO;
import odontologica.clinica.clinicaOdont.exceptions.dentista.DentistaAlreadsExistsException;
import odontologica.clinica.clinicaOdont.model.Dentista;
import odontologica.clinica.clinicaOdont.repository.DentistaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static odontologica.clinica.clinicaOdont.model.enums.Especialidade.ODONTOPEDIATRIA;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ValidadorDentistaTest {

    @Mock
    private DentistaRepository dentistaRepository;

    @InjectMocks
    private ValidadorDentista validadorDentista;

    // criar validaDentistaUpdate error e success
    // criar validaDentistaCreate error e success

    @Test
    @DisplayName("Erro - valida se já existe cro ao tentar criar.")
    void deveLancarExcecaoQuandoCroJaExiste() {
        // ARRANGE
        String cro = "45141";
        DentistaCreateDTO dto = new DentistaCreateDTO("sarah", cro, ODONTOPEDIATRIA, "11980598441", "sarahT@email.com");

        when(dentistaRepository.existsByCro(cro)).thenReturn(true);

        assertThrows(DentistaAlreadsExistsException.class, () -> validadorDentista.validaDentistaCreate(dto));

    }

    @Test
    @DisplayName("Erro - valida se já existe email ao tentar criar.")
    void deveLancarExcecaoQuandoEmailJaExiste() {
        // ARRANGE
        String email = "sarahT@email.com";
        DentistaCreateDTO dto = new DentistaCreateDTO("sarah", "45141", ODONTOPEDIATRIA, "11980598441", email);

        when(dentistaRepository.existsByEmail(email)).thenReturn(true);

        assertThrows(DentistaAlreadsExistsException.class, () -> validadorDentista.validaDentistaCreate(dto));

    }

    @Test
    @DisplayName("Erro - valida se já existe email ao tentar criar.")
    void deveLancarExcecaoQuandoTelefoneJaExiste() {
        // ARRANGE
        String telefone = "11980598441";
        DentistaCreateDTO dto = new DentistaCreateDTO("sarah", "45141", ODONTOPEDIATRIA, telefone, "sarahT@email.com");

        when(dentistaRepository.existsByTelefone(telefone)).thenReturn(true);

        assertThrows(DentistaAlreadsExistsException.class, () -> validadorDentista.validaDentistaCreate(dto));
    }

    @Test
    @DisplayName("Erro - valida se já existe email ao tentar criar.")
    void deveTerSucessoAoCriarDentista() {
        DentistaCreateDTO dto = new DentistaCreateDTO("sarah", "45141", ODONTOPEDIATRIA, "119800000000", "sarahT@email.com");

        Dentista dentista = new Dentista(dto);

        when((dentistaRepository.save(dentista))).thenReturn(dentista);

        assertDoesNotThrow(() -> validadorDentista.validaDentistaCreate(dto));
    }

}