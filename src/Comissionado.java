public class Comissionado extends Empregado implements Pagavel{
    double totalVendas;

    public Comissionado(String nome, String sobrenome, int numIdent){
        super(nome,sobrenome,numIdent);
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }

    @Override
    public double getValorAPagar(){
        double totalComissao = this.getTotalVendas() * 0.06;
        return totalComissao;
    }
}
