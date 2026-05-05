class Diretor extends Aprovador {
    public void aprovar(double valor) {
        if (valor > 500) {
            System.out.println("Aprovado pelo diretor.");
        }
    }
}