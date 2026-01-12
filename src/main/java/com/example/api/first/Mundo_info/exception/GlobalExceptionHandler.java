package com.example.api.first.Mundo_info.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.ZonedDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public MensagemErroResponse handlerMethodArgumentNotValidException(MethodArgumentNotValidException exception, HttpServletRequest request, HandlerMethod method) {
        return new MensagemErroResponse(HttpStatus.BAD_REQUEST,exception.getBindingResult().getFieldError().getDefaultMessage(),
                request.getRequestURI(),
                method.getMethod().getName(),
                ZonedDateTime.now());
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(CpfConflitoException.class)
    public MensagemErroResponse handlerConflitroException(CpfConflitoException exception, HttpServletRequest request, HandlerMethod method) {
        return new MensagemErroResponse(HttpStatus.CONFLICT,exception.getMessage(),
                request.getRequestURI(),
                method.getMethod().getName(),
                ZonedDateTime.now());
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(CodigoPaisConflitoException.class)
    public MensagemErroResponse handlerCodigoPaisConflitoException(CodigoPaisConflitoException exception, HttpServletRequest request, HandlerMethod method) {
        return new MensagemErroResponse(HttpStatus.CONFLICT,exception.getMessage(),
                request.getRequestURI(),
                method.getMethod().getName(),
                ZonedDateTime.now());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public MensagemErroResponse handlerRecursoNaoEncontradoException(RecursoNaoEncontradoException exception, HttpServletRequest request, HandlerMethod method) {
        return new MensagemErroResponse(HttpStatus.NOT_FOUND,exception.getMessage(),
                request.getRequestURI(),
                method.getMethod().getName(),
                ZonedDateTime.now());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public MensagemErroResponse handlerMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException exception, HttpServletRequest request, HandlerMethod method) {
        return new MensagemErroResponse(HttpStatus.BAD_REQUEST,exception.getMessage(),
                request.getRequestURI(),
                method.getMethod().getName(),
                ZonedDateTime.now());
    }
}
