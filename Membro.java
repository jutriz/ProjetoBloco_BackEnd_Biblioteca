package modelo;

public class Membro extends Usuario {

    private String matricula;
    private TipoMembro tipo;

    public Membro(int id, String nome, String matricula, TipoMembro tipo) {
        super(id, nome);
        this.matricula = matricula;
        this.tipo = tipo;
    }

    public String getMatricula() {
        return matricula;
    }

    public TipoMembro getTipo() {
        return tipo;
    }

    @Override
    public boolean podeGerenciarSistema() {
        return false;
    }
}