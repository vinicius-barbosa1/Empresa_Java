public class Tercerizado extends Empregado implements Pagavel{
//    String nome;
//    String sobrenome;
//    int numIdent;
    double horasTrabalhadas;

    public Tercerizado(String nome, String sobrenome, int numIdent){
        super(nome,sobrenome,numIdent);
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        if(horasTrabalhadas >= 0){
            this.horasTrabalhadas = horasTrabalhadas;
        }else{
            System.out.println("A quantidade de horas deve ser positivo.");
        }
    }


    @Override
    public double getValorAPagar() {
       double salarioTotal = this.getHorasTrabalhadas() * 8;
       return salarioTotal;
    }
}
