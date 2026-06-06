package validation;

public class TaskValidator {
    public static boolean isValid(String titulo, String descricao) {
        return !(titulo.isBlank() && descricao.isBlank());
    }
}
