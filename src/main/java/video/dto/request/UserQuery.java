package video.dto.request;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.Instant;

/**
 * &#064;Description:TODO
 * @Author:Administrator
 * @Create 2025/7/27
 */
@Data
@Schema(description = "用户数据传输对象")
public class UserQuery {
    @Size(min = 4, max = 20, message = "用户名长度必须在4到20个字符之间")
    @Schema(description = "用户名", example = "john_doe",requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Size(min = 6, max = 20, message = "密码长度必须在6到20个字符之间")
    @Schema(description = "密码", example = "newpassword123",requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;

    @Email(message = "邮箱格式不正确")
    @Schema(description = "邮箱", example = "john@example.com")
    private String email;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    @Schema(description = "用户状态", example = "1")
    private Integer status;

    @Schema(description = "查询开始时间")
    private Instant startAt;

    @Schema(description = "查询结束时间")
    private Instant endAt;

}
