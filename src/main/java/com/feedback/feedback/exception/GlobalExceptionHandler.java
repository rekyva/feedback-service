package com.feedback.feedback.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
    return handleException(ex, request, HttpStatus.BAD_REQUEST);
  }

  private ResponseEntity<Object> handleException(Exception ex, WebRequest request, HttpStatus status) {
    var errorBuilder = ErrorResponse.builder()
            .error(ex.getClass().getSimpleName())
            .status(status.value())
            .timestamp(LocalDateTime.now());

    if (ex instanceof MethodArgumentNotValidException) {
      errorBuilder.messageList(resolveMethodArgumentMessages(ex));
    }

    log.error(ex.getMessage(), ex);

    return handleExceptionInternal(ex, errorBuilder.build(), new HttpHeaders(), status, request);
  }

  private List<String> resolveMethodArgumentMessages(Exception ex) {
    var exception = (MethodArgumentNotValidException) ex;
    var bindingResult = exception.getBindingResult();

    var invalidFields = bindingResult.getFieldErrors()
            .stream()
            .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
            .collect(Collectors.toList());

    var globalErrors = bindingResult.getGlobalErrors()
            .stream()
            .map(DefaultMessageSourceResolvable::getDefaultMessage)
            .collect(Collectors.toList());

    invalidFields.addAll(globalErrors);
    return invalidFields;
  }


}