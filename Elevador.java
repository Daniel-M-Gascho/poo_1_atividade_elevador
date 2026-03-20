public class Elevador {

    private int andarAtual;
    private int andarMinimo;
    private int andarMaximo;
    private boolean portaAberta;

    public Elevador(int andarMinimo, int andarMaximo) {
        this.andarMinimo = andarMinimo;
        this.andarMaximo = andarMaximo;
        this.andarAtual = andarMinimo;
        this.portaAberta = false;
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("Erro: feche a porta antes de subir!");
        } else if (andarAtual >= andarMaximo) {
            System.out.println("Erro: já estamos no andar máximo (" + andarMaximo + ")!");
        } else {
            andarAtual++;
            System.out.println("Subindo... Andar atual: " + andarAtual);
        }
    }

    public void descer() {
        if (portaAberta) {
            System.out.println("Erro: feche a porta antes de descer!");
        } else if (andarAtual <= andarMinimo) {
            System.out.println("Erro: já estamos no andar mínimo (" + andarMinimo + ")!");
        } else {
            andarAtual--;
            System.out.println("Descendo... Andar atual: " + andarAtual);
        }
    }

    public void abrirPorta() {
        if (portaAberta) {
            System.out.println("A porta já está aberta!");
        } else {
            portaAberta = true;
            System.out.println("Porta aberta.");
        }
    }

    public void fecharPorta() {
        if (!portaAberta) {
            System.out.println("A porta já está fechada!");
        } else {
            portaAberta = false;
            System.out.println("Porta fechada.");
        }
    }

    public boolean isPortaAberta() {
        return portaAberta;
    }

    public void mostrarAndar() {
        System.out.println("Andar atual: " + andarAtual);
    }
}