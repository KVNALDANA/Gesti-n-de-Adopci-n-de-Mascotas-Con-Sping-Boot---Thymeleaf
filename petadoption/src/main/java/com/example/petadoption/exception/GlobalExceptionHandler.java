package com.example.petadoption.exception;


import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.dao.DataIntegrityViolationException;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ModelAndView handleResourceNotFound(ResourceNotFoundException exception) {
        return buildErrorView(HttpStatus.NOT_FOUND, "Recurso no encontrado", exception.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    public ModelAndView handleBusinessException(BusinessException exception) {
        return buildErrorView(HttpStatus.BAD_REQUEST, "Error de negocio", exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ModelAndView handleValidation(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .findFirst()
                .orElse("Existen datos invalidos en el formulario");

        return buildErrorView(HttpStatus.BAD_REQUEST, "Error de validacion", message);
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleGenericException(Exception exception) {
        return buildErrorView(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno", exception.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
public ModelAndView handleDataIntegrityViolation(DataIntegrityViolationException exception) {
    return buildErrorView(
            HttpStatus.BAD_REQUEST,
            "Operacion no permitida",
            "No se puede eliminar el registro porque tiene relaciones asociadas");
}


    private ModelAndView buildErrorView(HttpStatus status, String error, String message) {
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.setStatus(status);
        modelAndView.addObject("status", status.value());
        modelAndView.addObject("error", error);
        modelAndView.addObject("message", message);
        return modelAndView;
    }
}
