public class AssalariadoComissionado extends Comissionado implements Pagavel{
    double salarioBase = 1210.00; // Salario base de 1100 + 10% de bônus

    public AssalariadoComissionado(String nome, String sobrenome, int numIdent){
        super(nome,sobrenome,numIdent);
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    @Override
    public double getValorAPagar() {
        if(this.getTotalVendas() > 0){
            return salarioBase + super.getValorAPagar();
        }else{
            return salarioBase;
        }
    }
}
