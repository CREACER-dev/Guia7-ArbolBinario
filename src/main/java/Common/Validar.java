package Common;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Validar {

    public Validar() {
        throw new UnsupportedOperationException("La clase \"mostrar\" es utilitaria, no se puede instanciar");
    }

    public static boolean validarEntero(JPanel jPanel1, String dato) {
        try {
            Integer.parseInt(dato);
            return true;
        } catch (java.lang.NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    jPanel1,
                    "Valor invalido, inténtelo de nuevo.",
                    "¡Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
        return false;
    }

    public static boolean validarString(JPanel jPanel1, char c) {
        try {
            if ((c >= 65 && c <= 90) || (c >= 97 && c <= 122)) {
                return true;
            }
            throw new RuntimeException("Valor inválido");
        } catch (java.lang.RuntimeException ex) {
            JOptionPane.showMessageDialog(
                    jPanel1,
                    "Valor invalido, inténtelo de nuevo.",
                    "¡Error!",
                    JOptionPane.ERROR_MESSAGE
            );
        }
        return false;
    }
}
