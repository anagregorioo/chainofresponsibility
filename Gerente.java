class Gerente extends Aprovador {
    public void aprovar(double valor) {
        if (valor <= 500) {
            System.out.println("Aprovado pelo gerente.");
        } else if (proximo != null) {
            proximo.aprovar(valor);
        }
    }
}