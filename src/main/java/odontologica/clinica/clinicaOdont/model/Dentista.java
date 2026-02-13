package odontologica.clinica.clinicaOdont.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import odontologica.clinica.clinicaOdont.dto.dentista.DentistaCreateDTO;
import odontologica.clinica.clinicaOdont.model.enums.Especialidade;

@Entity
@Table(name = "tb_dentistas")
public class Dentista extends BaseEntidade {

    public Dentista() { }

    public Dentista(DentistaCreateDTO dto) {
        this.nome = dto.nome();
        this.cro = dto.cro();
        this.especialidade = dto.especialidade();
        this.telefone = dto.telefone();
        this.email = dto.email();
    }

    @NotBlank(message = "o atributo CRO é obrigatório.")
    @Column(nullable = false, unique = true)
    private String cro;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Especialidade deve conter somente: ORTODONTIA, ENDODONTIA, PERIODONTIA, ODONTOPEDIATRIA ou CIRURGIA_BUCAL")
    @Column(nullable = false)
    private Especialidade especialidade;

    @NotBlank(message = "o atributo TELEFONE é obrigatório.")
    @Column(nullable = false, unique = true)
    private String telefone;

    @NotBlank(message = "o atributo EMAIL é obrigatório.")
    @Column(nullable = false, unique = true)
    private String email;

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCro() {
        return cro;
    }

    public void setCro(String cro) {
        this.cro = cro;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
