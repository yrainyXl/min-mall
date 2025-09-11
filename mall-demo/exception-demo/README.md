# Spring Boot 异常处理与统一返回值规范
## 1、异常处理的意义
统一入口：避免分散 try-catch，降低维护成本。

统一格式：后端返回格式一致，前端好处理。

友好提示：用户看到的是简洁的提示，而不是堆栈信息。

安全性：避免敏感错误信息泄露。

## 2. 定义状态码与默认返回内容
### 2.1 ApiCode 枚举
```JAVA
public enum ApiCode {
    SUCCESS(200, "操作成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未认证，请登录"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    BUSINESS_ERROR(422, "业务处理异常"),
    INTERNAL_ERROR(500, "服务器内部错误");

    private final int code;
    private final String defaultMessage;

    ApiCode(int code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public int getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
}
```
3. 定义统一返回类 ApiResponse
```JAVA
import lombok.Data;

@Data
public class ApiResponse<T> {
private int code;
private String message;
private T data;

    // 使用 ApiCode 构造
    public static <T> ApiResponse<T> of(ApiCode apiCode, T data) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setCode(apiCode.getCode());
        resp.setMessage(apiCode.getDefaultMessage());
        resp.setData(data);
        return resp;
    }

    // 成功，使用默认提示
    public static <T> ApiResponse<T> success(T data) {
        return of(ApiCode.SUCCESS, data);
    }

    // 成功，自定义提示
    public static <T> ApiResponse<T> success(String message, T data) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setCode(ApiCode.SUCCESS.getCode());
        resp.setMessage(message);
        resp.setData(data);
        return resp;
    }

    // 错误，使用枚举默认提示
    public static <T> ApiResponse<T> error(ApiCode apiCode) {
        return of(apiCode, null);
    }

    // 错误，自定义提示
    public static <T> ApiResponse<T> error(ApiCode apiCode, String message) {
        ApiResponse<T> resp = new ApiResponse<>();
        resp.setCode(apiCode.getCode());
        resp.setMessage(message);
        resp.setData(null);
        return resp;
    }
}
```
4. 自定义业务异常类
```JAVA
public class BusinessException extends RuntimeException {
    private final ApiCode apiCode;
    
    // 使用默认的错误提示
    public BusinessException(ApiCode apiCode) {
        super(apiCode.getDefaultMessage());
        this.apiCode = apiCode;
    }

    // 自定义错误提示
    public BusinessException(ApiCode apiCode, String message) {
        super(message);
        this.apiCode = apiCode;
    }

    public ApiCode getApiCode() {
        return apiCode;
    }
}
```
5. 全局异常处理器
```JAVA
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 处理自定义业务异常
    @ExceptionHandler(BusinessException.class)
    public ApiResponse<?> handleBusinessException(BusinessException ex) {
        return ApiResponse.error(ex.getApiCode(), ex.getMessage());
    }

    // 处理参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<?> handleValidationException(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldError().getDefaultMessage();
        return ApiResponse.error(ApiCode.BAD_REQUEST, msg);
    }

    // 处理空指针异常
    @ExceptionHandler(NullPointerException.class)
    public ApiResponse<?> handleNullPointerException(NullPointerException ex) {
        return ApiResponse.error(ApiCode.INTERNAL_ERROR, "空指针异常，请联系管理员");
    }

    // 捕获所有其他异常
    @ExceptionHandler(Exception.class)
    public ApiResponse<?> handleException(Exception ex) {
        return ApiResponse.error(ApiCode.INTERNAL_ERROR);
    }
}
```
## 6. 参数校验示例（JSR-303）
### 6.1 DTO
```JAVA
public class UserDTO {
@NotNull(message = "用户ID不能为空")
private Long id;

    @NotBlank(message = "用户名不能为空")
    private String name;
}
```

### 6.2 Controller

```JAVA
import com.example.demo.common.ApiResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping("/create")
    public ApiResponse<UserDTO> createUser(@Validated @RequestBody UserDTO userDTO) {
        return ApiResponse.success(userDTO);
    }

    @GetMapping("/{id}")
    public ApiResponse<UserDTO> getUser(@PathVariable Long id) {
        if (id == 1L) {
            return ApiResponse.success(new UserDTO());
        } else {
            throw new BusinessException(ApiCode.NOT_FOUND, "用户不存在");
        }
    }
}
```