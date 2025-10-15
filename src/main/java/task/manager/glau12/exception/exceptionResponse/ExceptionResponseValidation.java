package task.manager.glau12.exception.exceptionResponse;

import java.util.List;

public record ExceptionResponseValidation(String mensagem, List<String> detalhes, String data) {
}
