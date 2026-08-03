package com.sxy.studentmanage.Exception;

import com.sxy.studentmanage.constant.SystemConstEnum;
import com.sxy.studentmanage.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;
import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Slf4j
@RestControllerAdvice // 全局异常处理器 + 自动 @ResponseBody
public class GlobalExceptionHandler {

    /**
     * 处理自定义异常
     *
     * @param e e
     * @return Result
     */
    @ExceptionHandler(BusinessException.class)
    public Result handleBusinessException(BusinessException e) {
        return Result.error(e.getMessage());
    }

    // 捕获@Valid 字段校验注解的类
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        System.out.println("进来了");
        ex.getBindingResult().getFieldErrors().forEach(e ->
                System.out.println(e.getField() + " -> " + e.getDefaultMessage())
        );
        BindingResult bindingResult = ex.getBindingResult();
        Class<?> clazz = Objects.requireNonNull(bindingResult.getTarget()).getClass();

        for (Field field : clazz.getDeclaredFields()) {
            List<FieldError> fieldErrors = bindingResult.getFieldErrors(field.getName());
            if (fieldErrors.isEmpty()) continue;

            String msg = fieldErrors.stream()
                    .sorted(Comparator.comparingInt(this::errorPriority))
                    .map(FieldError::getDefaultMessage)
                    .findFirst()
                    .orElse(null);

            return Result.error(msg);
        }
        return Result.error(SystemConstEnum.PARAM_ERROR.getStringValue());
    }

  /*  @ExceptionHandler(MethodArgumentNotValidException.class)
    public void handleValidation(MethodArgumentNotValidException msg, HttpServletResponse response) throws IOException {
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(JSONUtil.toJsonStr(Result.error(String.valueOf(msg))));
    }*/

    private int errorPriority(FieldError error) {
        String code = error.getCode();
        if (code == null) return 99;
        switch (code) {
            case "NotBlank":
            case "NotNull":
            case "NotEmpty":
                return 1;
            case "Size":
            case "Length":
                return 2;
            case "Min":
            case "Max":
            case "DecimalMin":
            case "DecimalMax":
                return 3;
            case "Pattern":
                return 4;
            case "Email":
                return 5;
            default:
                return 99;
        }
    }

    // 捕获Validated 字段校验注解的类
    @ExceptionHandler(ConstraintViolationException.class)
    public Result handleValidatedException(ConstraintViolationException e) {
        return Result.error(e.getMessage().split(":")[1]);
    }
}
