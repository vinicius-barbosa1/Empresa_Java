public abstract class Conta {
    int dia;
    int mes;
    double valor;
    String descricao;

    public Conta(int dia, int mes, double valor, String descricao){
        setDia(dia);
        setMes(mes);
        setValor(valor);
        setDescricao(descricao);
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        if(dia <= 0){
            System.out.println("Dia inexistente.");
        }else {
            this.dia = dia;
        }
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        if(mes < 0 || mes> 12){
            System.out.println("Mês inexistente.");
        }else {
            this.mes = mes;
        }
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if(valor <= 0){
            System.out.println("Valor não pode ser negativo ou zero.");
        }else {
            this.valor = valor;
        }
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString(){
        return "Vencimento dia: " + getDia() + "/" + getMes() + " | Valor: " + getValor();
    }
}
