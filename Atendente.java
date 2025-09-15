public class Atendente extends Usuario {
    private double valorEmCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha);
        this.valorEmCaixa = 0.0;
    }

    @Override
    public boolean isAdministrador() {
        return false;
    }

    public void receberPagamento(double valor) {
        valorEmCaixa += valor;
        System.out.println("Pagamento de R$" + valor + " recebido. Valor em caixa: R$" + valorEmCaixa);
    }

    public void fecharCaixa() {
        System.out.println("Caixa fechado com R$" + valorEmCaixa);
        valorEmCaixa = 0.0;
    }

    public double getValorEmCaixa() {
        return valorEmCaixa;
    }
}
