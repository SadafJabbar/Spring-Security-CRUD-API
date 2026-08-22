package spring_security.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<Map<String,Object>> userNotFoundException(UserNotFound userNotFound, WebRequest webRequest){
        Map<String,Object> map=new HashMap<>();
        map.put("timestamp", LocalDateTime.now());
        map.put("message",userNotFound.getMessage());
        map.put("status", HttpStatus.NOT_FOUND.value());
        map.put("path",webRequest.getDescription(false).replace("uri=",""));
        return ResponseEntity.ok(map);
    }
    @ExceptionHandler(UserNameNotFound.class)
    public ResponseEntity<Map<String,Object>> userNameNotFoundException(UserNameNotFound userNameNotFound, WebRequest webRequest){
        Map<String,Object> map=new HashMap<>();
        map.put("timestamp", LocalDateTime.now());
        map.put("message",userNameNotFound.getMessage());
        map.put("status", HttpStatus.NOT_FOUND.value());
        map.put("path",webRequest.getDescription(false).replace("uri=",""));
        return ResponseEntity.ok(map);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> globalException(Exception exception, WebRequest webRequest){
        Map<String,Object> map=new HashMap<>();
        map.put("timestamp", LocalDateTime.now());
        map.put("message",exception.getMessage());
        map.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        map.put("path",webRequest.getDescription(false).replace("uri=",""));
        return ResponseEntity.ok(map);
    }
}
