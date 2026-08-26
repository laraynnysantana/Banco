public class PJ extends Conta{
    private String numero;
    private String agencia;
    private String titular;
    private double saldo;

    public PJ(String numero, String agencia, String titular, double saldoInicial) {
        super(numero, agencia, titular, saldoInicial);
    }
}
