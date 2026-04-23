package atividadepp.Controller;

import atividadepp.Models.Cargos;

import java.util.ArrayList;

public class CargoControle {
    private ArrayList<Cargos> cargos;

    public CargoControle() {
        cargos = new ArrayList<>();
    }

    public Cargos buscarCargo(String nome) {
        for (Cargos c : cargos) {
            if (c.getNome() != null && c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public boolean cadastrarCargo(Cargos cargo) {
        Cargos c = buscarCargo(cargo.getCodigo());
        if (c != null) return false;

        cargos.add(cargo);
        return true;
    }

    public ArrayList<Cargos> getCargos(){
        return this.cargos;
    }
}