public class Main {
    public static void main(String[] args) {

        Elevador elevador = new Elevador(0, 5);

        System.out.println("=== Simulação do Elevador ===\n");

        elevador.mostrarAndar();

        // Teste: subir com porta aberta
        elevador.abrirPorta();
        elevador.subir();

        // Subindo até o andar 3
        elevador.fecharPorta();
        elevador.subir();
        elevador.subir();
        elevador.subir();

        elevador.mostrarAndar();
        elevador.descer();

        // Verificando estado da porta
        if (elevador.isPortaAberta()) {
            System.out.println("Porta: ABERTA");
        } else {
            System.out.println("Porta: FECHADA");
        }

        // Teste: tentar passar do andar máximo
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();

        // Teste: tentar passar do andar mínimo
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
    }
}