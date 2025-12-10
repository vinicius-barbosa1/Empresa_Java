//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ControlePagamento lista = new ControlePagamento();
        Assalariado a1 = new Assalariado("Vinicius", "Barbosa", 111); // Salário Base = 1100
        Assalariado a2 = new Assalariado("Carlos", "Santos", 222);
        lista.adicionarPagavel(a1);
        lista.adicionarPagavel(a2);

        Tercerizado t1 = new Tercerizado("Lucas", "Silva", 333);
        Tercerizado t2 = new Tercerizado("Felipe", "Cavalcante", 444);
        t1.setHorasTrabalhadas(20); // R$160
        t1.setHorasTrabalhadas(40); // R$320
        lista.adicionarPagavel(t1);
        lista.adicionarPagavel(t2);


        Comissionado c1 = new Comissionado("Matheus", "Teixeira", 555);
        Comissionado c2 = new Comissionado("Pedro", "Almeida", 666);
        c1.setTotalVendas(20000); // R$1200
        c2.setTotalVendas(15000); // R$900
        lista.adicionarPagavel(c1);
        lista.adicionarPagavel(c2);

        AssalariadoComissionado ac1 = new AssalariadoComissionado("Rafael", "Oliveira", 777); // Salário Base = 1210
        AssalariadoComissionado ac2 = new AssalariadoComissionado("Thiago", "Rocha", 888);
        lista.adicionarPagavel(ac1);
        lista.adicionarPagavel(ac2);

        Titulo tit1 = new Titulo(5,9,250.00, "Título 1");
        Titulo tit2 = new Titulo(20,12,300.00, "Título 2");
        lista.adicionarPagavel(tit1);
        lista.adicionarPagavel(tit2);

        Concessionaria con1 = new Concessionaria(32, 12, 500, "Conta de luz");
        Concessionaria con2 = new Concessionaria(16, 11, 1200, "Conta de água");
        lista.adicionarPagavel(con1);
        lista.adicionarPagavel(con2);

        // lista.listarPagavel(); // listando todos os PAGÁVEIS

        // System.out.println("\n Total a Pagar da lista inteira: R$" + lista.getTotalAPagar());

        // lista.removerPagavel(tit1);

        // System.out.println("\n Total a Pagar da lista inteira: R$" + lista.getTotalAPagar()); // sem o tit1 na lista

        lista.gerarRelatorioMensal();






    }
}