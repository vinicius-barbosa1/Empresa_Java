public class Concessionaria extends Conta implements Pagavel{
    public Concessionaria(int dia, int mes, double valor,String descricao){
        super(dia, mes, valor, descricao);
    }

    @Override
    public double getValorAPagar() {
        return getValor();
    }
}
