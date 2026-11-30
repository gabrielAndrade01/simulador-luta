package servicos;

import entidades.LutaMultiplayer;
import entidades.Lutador;
import java.util.ArrayList;
import java.util.List;

public class UfcService {
    private final List<Lutador> lutadores = new ArrayList<>();

    public boolean cadastrarLutador(Lutador lutador) {
        if (lutador.getCategoriaEnum().name().equals("DESCLASSIFICADO")) {
            return false;
        }
        lutadores.add(lutador);
        return true;
    }

    public List<Lutador> listarLutadores() {
        return lutadores;
    }

    public boolean estaVazio() {
        return lutadores.isEmpty();
    }

    public int quantidadeLutadores() {
        return lutadores.size();
    }

    public Lutador obterLutador(int indice) {
        return lutadores.get(indice);
    }

    public void realizarLutaUnica(int indiceLutador) {
        Lutador escolhido = obterLutador(indiceLutador);
        escolhido.apresentar();
        escolhido.lute();
        escolhido.status();
    }

    public void realizarLutaMultiplayer(int idxDesafiante, int idxDesafiado, int numRounds) {
        LutaMultiplayer luta = new LutaMultiplayer(
                obterLutador(idxDesafiante), 
                obterLutador(idxDesafiado), 
                numRounds
        );
        luta.marcarLuta();
        luta.fight();
    }
}