package com.stockfacil.exception;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.*;
import java.util.*;
@RestControllerAdvice
public class TratadorErros {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validacao(MethodArgumentNotValidException e){
        Map<String,String> campos=new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors().forEach(erro->campos.put(erro.getField(),erro.getDefaultMessage()));
        return ResponseEntity.badRequest().body(Map.of("mensagem","Dados inválidos","campos",campos));
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,String>> negocio(ResponseStatusException e){
        return ResponseEntity.status(e.getStatusCode()).body(Map.of("mensagem",e.getReason()==null?"Erro na operação":e.getReason()));
    }
}
