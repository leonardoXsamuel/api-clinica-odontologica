package odontologica.clinica.clinicaOdont.service.validator.dentista;

import odontologica.clinica.clinicaOdont.dto.dentista.DentistaUpdateDTO;
import odontologica.clinica.clinicaOdont.model.Dentista;
import org.springframework.stereotype.Component;

@Component
public class AtualizarAtributosDentista {

    public void atualizarAtributos(Dentista antigoDentista, DentistaUpdateDTO dto) {
        antigoDentista.setNome(dto.nome());
        antigoDentista.setCro(dto.cro());
        antigoDentista.setEspecialidade(dto.especialidade());
        antigoDentista.setTelefone(dto.telefone());
        antigoDentista.setEmail(dto.email());
    }

}
