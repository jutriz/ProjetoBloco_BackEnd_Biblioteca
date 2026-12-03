package modelo;

public class Bibliotecario extends Usuario {

    public Bibliotecario(int id, String nome) {
        super(id, nome);
    }

    @Override
    public boolean podeGerenciarSistema() {
        return true;
    }
}