package video.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import video.dto.request.UserCreateDTO;
import video.dto.request.UserQuery;
import video.dto.request.UserUpdateDTO;
import video.dto.response.UserResponseDTO;
import video.entity.User;
import video.service.impl.UserServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "用户管理", description = "用户相关操作接口")
@Validated
public class UserController {

    private final UserServiceImpl userService;

    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取用户详情",
            description = "根据ID获取完整用户信息",
            responses = {
                    @ApiResponse(responseCode = "200", description = "成功"),
                    @ApiResponse(responseCode = "404", description = "用户不存在")
            })
    public ResponseEntity<UserResponseDTO> getUserById(
            @Parameter(description = "用户ID", required = true, example = "1")
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id) {

        User user = userService.getById(id);

        return ResponseEntity.ok(userService.convertToUserResponseDto(user));
    }

    @PostMapping("pageUsers")
    @Operation(
            summary = "获取用户列表", description = "分页获取用户列表",
            parameters = {
                    @Parameter(
                            name = "page",
                            description = "页码",
                            in = ParameterIn.QUERY,
                            schema = @Schema(type = "integer", defaultValue = "0", example = "0")
                    ),
                    @Parameter(
                            name = "size",
                            description = "每页数量",
                            in = ParameterIn.QUERY,
                            schema = @Schema(type = "integer", defaultValue = "10", example = "10")
                    ),
                    @Parameter(
                            name = "sort",
                            description = "排序字段，格式: property,desc|asc",
                            in = ParameterIn.QUERY,
                            schema = @Schema(type = "string", example = "createdAt,desc")
                    )
            },
            responses = @ApiResponse(
                    responseCode = "200",
                    description = "分页用户列表",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Page.class)
                    )
            )

    )
    public ResponseEntity<IPage<User>> pageUsers(@RequestParam(defaultValue = "1") Integer pageNum,
                                                 @RequestParam(defaultValue = "10") Integer pageSize,
                                                 @RequestBody UserQuery userQuery) {
        IPage<User> page = userService.pageUsersWithCondition(pageNum,pageSize,userQuery);
        return ResponseEntity.ok(page);
    }

    @PostMapping
    @Operation(summary = "创建用户",description = "创建新用户")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UserResponseDTO> createUser(
             @RequestBody @Valid
             @Schema(description = "用户数据",requiredMode = Schema.RequiredMode.REQUIRED)
             UserCreateDTO userCreateDTO) {
        User user = userService.convertToUserCreateEntity(userCreateDTO);

        userService.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.convertToUserResponseDto(user));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新用户信息", description = "更新指定用户的详细信息")
    public ResponseEntity<UserResponseDTO> updateUser(
            @Parameter(description = "用户ID", required = true, example = "1")
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id,
            @Parameter(description = "用户更新信息", required = true)
            @Valid @RequestBody UserUpdateDTO userUpdateDTO) {

        User user = userService.convertToUserUpdateEntity(userUpdateDTO);

        userService.updateById(user);

        return ResponseEntity.ok(userService.convertToUserResponseDto(user));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户", description = "删除指定用户")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "用户ID", required = true, example = "1")
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id) {
        userService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "搜索用户", description = "根据关键字搜索用户")
    public ResponseEntity<List<UserResponseDTO>> searchUsers(
            @Parameter(description = "搜索关键字", required = true)
            @RequestParam String keyword) {
        List<UserResponseDTO> users = userService.searchUsers(keyword);
        return ResponseEntity.ok(users);
    }
}