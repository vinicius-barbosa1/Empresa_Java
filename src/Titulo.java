import java.time.LocalDate;

public class Titulo extends Conta implements Pagavel{

    public Titulo(int dia, int mes, double valor, String descricao){
        super(dia, mes, valor, descricao);
    }

    LocalDate hoje = LocalDate.now();
    LocalDate dataVencimento = LocalDate.of(hoje.getYear(), getMes(), getDia());

    @Override
    public double getValorAPagar() {
        if (hoje.isAfter(dataVencimento)) {
           dataVencimento = dataVencimento.plusYears(1);
        }

        if (hoje.isBefore(dataVencimento)) {
            return valor;
        }
        return valor*1.1;
    }
}
