import java.util.ArrayList;

public class ControlePagamento {
    public double salario = 954.00;
    public double hora = 8.00;

    ArrayList<Pagavel> gastos = new ArrayList<>();

    public void adicionarPagavel(Pagavel pagavel){
        gastos.add(pagavel);
    }
    public void listarPagavel(){
        for(Pagavel p: gastos){
            System.out.println(p);
        }
    }
    public void removerPagavel(Pagavel pagavel){
        gastos.remove(pagavel);
    }

    public double getTotalAPagar() {
        double total = 0;
        for (Pagavel p : gastos) {
            total += p.getValorAPagar();
        }
        return total;
    }

    public void gerarRelatorioMensal() {
        System.out.println("--- RESUMO DE CONTAS A PAGAR ---");
        double totalContas = 0;
        double totalFuncionarios = 0;

        for (Pagavel p : gastos) {
            if (p instanceof Assalariado a) {
                double valor = a.getValorAPagar();
                System.out.printf("Funcionario: %s %s | Valor: R$ %.2f%n", a.getNome(), a.getSobrenome(), valor);
                totalFuncionarios += valor;

            }
            else if(p instanceof Comissionado com){
                double valor = com.getValorAPagar();
                System.out.printf("Funcionario: %s %s | Valor: R$ %.2f%n", com.getNome(), com.getSobrenome(), valor);
                totalFuncionarios += valor;
            }

            else if(p instanceof Tercerizado t){
                double valor = t.getValorAPagar();
                System.out.printf("Funcionario: %s %s | Valor: R$ %.2f%n", t.getNome(), t.getSobrenome(), valor);
                totalFuncionarios += valor;
            }

            else if (p instanceof Conta c) {
                // Se for uma conta, faz o 'cast' para acessar atributos específicos.
                double valor = c.getValor();
                System.out.printf("Conta: %s | Valor: R$ %.2f%n", c.getDescricao(), valor);
                totalContas += valor;
            }
        }

        System.out.println("---------------------------------");
        System.out.printf("Total Contas: R$ %.2f%n", totalContas);
        System.out.printf("Total Funcionários: R$ %.2f%n", totalFuncionarios);
        System.out.println("---------------------------------");
        System.out.printf("TOTAL GERAL A PAGAR NO MÊS: R$ %.2f%n", getTotalAPagar());
    }
}
