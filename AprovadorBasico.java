class AprovadorBasico extends Aprovador {
    public void aprovar(double valor) {
        if (valor <= 100) {
            System.out.println("Aprovado automaticamente.");
        } else if (proximo != null) {
            proximo.aprovar(valor);
        }
    }
}