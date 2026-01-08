// fichier pour les messages d'exception
package exception;

public class EmployeException extends Exception {
    private static final long serialVersionUID = 1L;

    public EmployeException(String message) {
        super(message);
    }
}
