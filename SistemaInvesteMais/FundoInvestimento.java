public class FundoInvestimento extends Investimento {
    private String nomeFundo;
    private String cnpjGestora;
    private double taxaAdministracaoAnual;

    public FundoInvestimento(Cliente cliente, double valorInicial, String nomeFundo, String cnpjGestora,
            double taxaAdministracaoAnual) {
        super(cliente, valorInicial);
        this.nomeFundo = nomeFundo;
        this.cnpjGestora = cnpjGestora;
        this.taxaAdministracaoAnual = taxaAdministracaoAnual;
    }

    public String getNomeFundo() {
        return nomeFundo;
    }

    public void setNomeFundo(String nomeFundo) {
        this.nomeFundo = nomeFundo;
    }

    public String getCnpjGestora() {
        return cnpjGestora;
    }

    public void setCnpjGestora(String cnpjGestora) {
        this.cnpjGestora = cnpjGestora;
    }

    public double getTaxaAdministracaoAnual() {
        return taxaAdministracaoAnual;
    }

    public void setTaxaAdministracaoAnual(double taxaAdministracaoAnual) {
        this.taxaAdministracaoAnual = taxaAdministracaoAnual;
    }

    @Override
    public double calcularSaldoProjetado(int numeroMeses) {
        double taxaAdministracaoMensal = taxaAdministracaoAnual / 12.0;
        double saldoProjetado = getSaldo();
        for (int i = 0; i < numeroMeses; i++) {
            double saldoProjetadoMesAnterior = saldoProjetado;
            double saldoProjetadoMes = saldoProjetadoMesAnterior * (1 + 0.01);
            double taxaAdmDoMesProjetado = saldoProjetadoMesAnterior * taxaAdministracaoMensal;
            saldoProjetadoMes -= taxaAdmDoMesProjetado;
            saldoProjetado = saldoProjetadoMes;
        }
        return saldoProjetado;
    }

    @Override
    public void simularPassagemDeMes() {
        double rendimentoBruto = getSaldo() * 0.01;
        double taxaAdmDevida = getSaldo() * (taxaAdministracaoAnual / 12.0);
        setSaldo(Math.max(0, getSaldo() + rendimentoBruto - taxaAdmDevida));
    }
}
