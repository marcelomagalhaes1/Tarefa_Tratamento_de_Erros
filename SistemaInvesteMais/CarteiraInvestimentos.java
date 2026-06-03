import java.util.ArrayList;
import java.util.List;

public class CarteiraInvestimentos {
    private Cliente cliente;
    private List<Investimento> investimentos;

    public CarteiraInvestimentos(Cliente cliente) {
        this.cliente = cliente;
        this.investimentos = new ArrayList<>();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Investimento> getInvestimentos() {
        return investimentos;
    }

    public void adicionarInvestimento(Investimento investimento) {
        if (investimento.getCliente() == this.cliente) {
            investimentos.add(investimento);
        }
    }

    public double calcularValorTotalInvestido() {
        double total = 0;
        for (int i = 0; i < investimentos.size(); i++) {
            total += investimentos.get(i).getSaldo();
        }
        return total;
    }
}
