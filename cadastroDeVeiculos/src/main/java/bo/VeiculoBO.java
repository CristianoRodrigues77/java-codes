package bo;

import dao.VeiculoDAO;
import java.util.List;
import models.Veiculo;

public class VeiculoBO {

    private VeiculoDAO dao;

    public VeiculoBO() {
        this.dao = new VeiculoDAO();
    }

    public void salvar(Veiculo veiculo) throws Exception {
        validarPlaca(veiculo);
        dao.salvar(veiculo);
    }

    public void editar(Veiculo veiculo) throws Exception {
        validarPlaca(veiculo);
        dao.editar(veiculo);
    }

    public int excluir(int id) {
        return dao.excluir(id);
    }

    public List<Veiculo> listarTodos() {
        return dao.listarTodos();
    }

    public Veiculo listarPorId(int id) {
        return dao.listarPorID(id);
    }

    public void validarPlaca(Veiculo veiculo) throws Exception {  //Validar placa
        if (veiculo.getPlaca() == null || veiculo.getPlaca().trim().isEmpty()) {
            throw new Exception("A placa não pode estar vazia.");

        }
        String placaSemEspacos = veiculo.getPlaca().trim();

        if (placaSemEspacos.length() != 7) {
            System.out.println("A placa deve ter exatamente 7 caracteres.");
        }

    }

}
