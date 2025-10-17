
public class personagem {
    private String nome;
    private int pontosDeVida;
    private int forca;
    private int defesa;
    
    // Métodos
    public void apresentar() {
        System.out.println("Olá, eu sou " + this.nome + ", tenho " + this.pontosDeVida + " de vida, " + this.forca + " de força e " + this.defesa + " de defesa.");
    }
    
    public void atacar(personagem alvo) {
        int dano = this.forca - alvo.defesa;
        if (dano < 0) dano = 0;
        alvo.pontosDeVida -= dano;
        System.out.println(this.nome + " atacou " + alvo.nome + " causando " + dano + " de dano.");
    }

    // Getters e Setters
    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public String getNome() {
        return this.nome;
    }

    public int getPontosdeVida() {
        return this.pontosDeVida;
    }

    public void setPontosdeVida(int pontosDeVida) {
        this.pontosDeVida = pontosDeVida;
    }

    public int getForca() {
        return this.forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getDefesa() {
        return this.defesa;
    }

    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }
}

