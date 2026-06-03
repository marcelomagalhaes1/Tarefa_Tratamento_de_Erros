public class Main {
    public static void main(String[] args) {

        Cliente cliente1 = new PessoaFisica("Nao Sei", "naosei@email.com", "123.456.789-10");
        Cliente cliente2 = new PessoaJuridica("Empresa Sei la", "empresaseila@email.com", "12.345.678/9101-11");

        CarteiraInvestimentos carteira1 = new CarteiraInvestimentos(cliente1);
        CarteiraInvestimentos carteira2 = new CarteiraInvestimentos(cliente2);

        TesouroPrefixado tesouro = new TesouroPrefixado(cliente1, 10000.0, "Tesouro Prefixado 2029", 0.12);
        FundoInvestimento fundo = new FundoInvestimento(cliente1, 5000.0, "Fundo Renda Fixa", "12.345.678/9101-11", 0.02);
        AcaoBolsa acao = new AcaoBolsa(cliente1, 3000.0, "PETR4", "Petrobras", 10.0);

        carteira1.adicionarInvestimento(tesouro);
        carteira1.adicionarInvestimento(fundo);
        carteira1.adicionarInvestimento(acao);

        Debenture debenture = new Debenture(cliente2, 20000.0, "Sei la Emissora S.A.", 0.14, 0.20);
        AcaoBolsa acao2 = new AcaoBolsa(cliente2, 8000.0, "VALE3", "Vale", 15.0);

        carteira2.adicionarInvestimento(debenture);
        carteira2.adicionarInvestimento(acao2);

        tesouro.aplicar(2000.0);
        System.out.println("Saldo tesouro apos aplicar 2000: " + tesouro.getSaldo());

        fundo.resgatar(1000.0);
        System.out.println("Saldo fundo apos resgatar 1000: " + fundo.getSaldo());

        debenture.aplicar(5000.0);
        System.out.println("Saldo debenture apos aplicar 5000: " + debenture.getSaldo());

        System.out.println("Total investido cliente1: " + carteira1.calcularValorTotalInvestido());
        System.out.println("Total investido cliente2: " + carteira2.calcularValorTotalInvestido());

        tesouro.simularPassagemDeMes();
        fundo.simularPassagemDeMes();
        acao.simularPassagemDeMes();
        debenture.simularPassagemDeMes();
        acao2.simularPassagemDeMes();

        System.out.println("");
        System.out.println("Apos 1 mes:");
        System.out.println("Tesouro: " + tesouro.getSaldo());
        System.out.println("Fundo: " + fundo.getSaldo());
        System.out.println("Acao cliente1: " + acao.getSaldo());
        System.out.println("Total cliente1: " + carteira1.calcularValorTotalInvestido());
        System.out.println("Debenture: " + debenture.getSaldo());
        System.out.println("Acao cliente2: " + acao2.getSaldo());
        System.out.println("Total cliente2: " + carteira2.calcularValorTotalInvestido());

        System.out.println("");
        System.out.println("Projecao tesouro 12 meses: " + tesouro.calcularSaldoProjetado(12));
        System.out.println("Projecao fundo 12 meses: " + fundo.calcularSaldoProjetado(12));
        System.out.println("Projecao debenture 12 meses: " + debenture.calcularSaldoProjetado(12));

        if (cliente2 instanceof PessoaFisica) {
            TesouroPrefixado tesouroPJ = new TesouroPrefixado(cliente2, 1000.0, "Titulo Invalido", 0.10);
        } else {
            return;
        }

        if (cliente1 instanceof PessoaJuridica) {
            Debenture debenturePF = new Debenture(cliente1, 1000.0, "Empresa X", 0.12, 0.20);
        } else {
            return;
        }

        TesouroPrefixado tesouroDePF = new TesouroPrefixado(cliente1, 500.0, "Titulo PF", 0.10);
        carteira2.adicionarInvestimento(tesouroDePF);
        System.out.println("Investimentos na carteira2 apos tentativa invalida: " + carteira2.getInvestimentos().size());
    }
}
