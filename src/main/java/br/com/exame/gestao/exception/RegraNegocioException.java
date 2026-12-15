package br.com.exame.gestao.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
@ResponseStatus(HttpStatus.CONFLICT)
public class RegraNegocioException extends RuntimeException { public RegraNegocioException(String m){super(m);} }
