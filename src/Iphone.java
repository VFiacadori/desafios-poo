public class Iphone implements NavegadorInternet,ReprodutorMusical,AparelhoTelefonico{
    public Iphone() {
    }

    @Override
    public void tocar() {
        System.out.println("Agora tocando música");
    }

    @Override
    public void pausar() {
        System.out.println("Música foi pausada");
    }

    @Override
    public void selecionarMusica() {
        System.out.println("Música selecionada");
    }

    @Override
    public void atender() {
        System.out.println("Ligação atendida");
    }

    @Override
    public void ligar() {
        System.out.println("Ligando");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz");
    }

    @Override
    public void exibirPagina() {
        System.out.println("Agora exibindo dio.me");
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Abrindo nova aba");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Atualizando página");
    }
}
