public class AcaoBolsa extends Investimento {
    private String codigoAcao;
    private String nomeEmpresa;
    private double taxaCorretagemFixaMensal;

    public AcaoBolsa(Cliente cliente, double valorInicial, String codigoAcao, String nomeEmpresa,
            double taxaCorretagemFixaMensal) {
        super(cliente, valorInicial);
        this.codigoAcao = codigoAcao;
        this.nomeEmpresa = nomeEmpresa;
        this.taxaCorretagemFixaMensal = taxaCorretagemFixaMensal;
    }

    public String getCodigoAcao() {
        return codigoAcao;
    }

    public void setCodigoAcao(String codigoAcao) {
        this.codigoAcao = codigoAcao;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public double getTaxaCorretagemFixaMensal() {
        return taxaCorretagemFixaMensal;
    }

    public void setTaxaCorretagemFixaMensal(double taxaCorretagemFixaMensal) {
        this.taxaCorretagemFixaMensal = taxaCorretagemFixaMensal;
    }

    @Override
    public double calcularSaldoProjetado(int numeroMeses) {
        double saldoBrutoProjetado = getSaldo() * Math.pow((1 + 0.008), numeroMeses);
        double totalCorretagem = taxaCorretagemFixaMensal * numeroMeses;
        return Math.max(0, saldoBrutoProjetado - totalCorretagem);
    }

    @Override
    public void simularPassagemDeMes() {
        setSaldo(getSaldo() * (1 + 0.008));
        setSaldo(Math.max(0, getSaldo() - taxaCorretagemFixaMensal));
    }
}
