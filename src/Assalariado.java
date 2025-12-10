public class Assalariado extends Empregado implements Pagavel{

    final double salarioBase = 1100.00;
//    String nome;
//    String sobrenome;
//    int numIdent;
    double horasTrabalhadas;

    public Assalariado(String nome, String sobrenome, int numIdent){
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
        if(this.getHorasTrabalhadas() <= 40){
           // System.out.println("Total a Pagar: ");
            return salarioBase;
        }else{
            double horaExtra = this.getHorasTrabalhadas() - 40;
            return horaExtra*8 + salarioBase;
        }
    }
}
