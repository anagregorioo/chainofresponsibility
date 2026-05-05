public class Main {
    public static void main(String[] args) {
        Aprovador basico = new AprovadorBasico();
        Aprovador gerente = new Gerente();
        Aprovador diretor = new Diretor();

        basico.setProximo(gerente);
        gerente.setProximo(diretor);

        basico.aprovar(50);
        basico.aprovar(300);
        basico.aprovar(1000);
    }
}