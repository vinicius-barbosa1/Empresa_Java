public abstract class Empregado {

    String nome;
    String sobrenome;
    int numIdent;

    public Empregado(String nome, String sobrenome, int numIdent){
        setNome(nome);
        setSobrenome(sobrenome);
        setNumIdent(numIdent);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public int getNumIdent() {
        return numIdent;
    }

    public void setNumIdent(int numIdent) {
        this.numIdent = numIdent;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() + " " + getSobrenome() + " | Identificador: " + getNumIdent();
    }
}
