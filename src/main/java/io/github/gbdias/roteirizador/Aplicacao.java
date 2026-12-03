package io.github.gbdias.roteirizador;

/**
 * Ponto de entrada do Roteirizador de Entregas.
 *
 * <p>No dia 1 ela so prova que o ambiente funciona. A partir do dia 2 o
 * dominio (Pedido, Veiculo, Local) entra no pacote {@code domain}.
 */
public class Aplicacao {

    static String saudacao() {
        return "Roteirizador de Entregas - Distribuidora Alfa (CD Barueri/SP)";
    }

    public static void main(String[] args) {
        System.out.println(saudacao());
    }
}
