package video.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.annotations.*;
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
@Api(tags = "用户管理", value = "用户相关操作接口")
@Validated
public class UserController {

    private final UserServiceImpl userService;

    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "获取用户详情", notes = "根据ID获取用户详细信息")
    @ApiResponses({
            @ApiResponse(code = 200, message = "成功获取用户信息"),
            @ApiResponse(code = 404, message = "用户不存在"),
            @ApiResponse(code = 400, message = "参数验证失败")
    })
    public ResponseEntity<UserResponseDTO> getUserById(
            @ApiParam(value = "用户ID", required = true, example = "1")
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id) {

        User user = userService.getById(id);

        return ResponseEntity.ok(userService.convertToUserResponseDto(user));
    }

    @GetMapping
    @ApiOperation(value = "获取用户列表", notes = "分页获取用户列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "页码", dataType = "int", paramType = "query", example = "0"),
            @ApiImplicitParam(name = "size", value = "每页数量", dataType = "int", paramType = "query", example = "10"),
            @ApiImplicitParam(name = "sort", value = "排序字段", dataType = "string", paramType = "query", example = "createdAt,desc")
    })
    public ResponseEntity<IPage<User>> pageUsers(@RequestParam(defaultValue = "1") Integer pageNum,
                                                            @RequestParam(defaultValue = "10") Integer pageSize, UserQuery userQuery) {
        IPage<User> page = userService.pageUsersWithCondition(pageNum,pageSize,userQuery);
        return ResponseEntity.ok(page);
    }

    @PostMapping
    @ApiOperation(value = "创建用户", notes = "创建新用户")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UserResponseDTO> createUser(
            @ApiParam(value = "用户创建信息", required = true)
            @Valid @RequestBody UserCreateDTO userCreateDTO) {
        User user = userService.convertToUserCreateEntity(userCreateDTO);

        userService.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.convertToUserResponseDto(user));
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "更新用户信息", notes = "更新指定用户的详细信息")
    public ResponseEntity<UserResponseDTO> updateUser(
            @ApiParam(value = "用户ID", required = true, example = "1")
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id,
            @ApiParam(value = "用户更新信息", required = true)
            @Valid @RequestBody UserUpdateDTO userUpdateDTO) {

        User user = userService.convertToUserUpdateEntity(userUpdateDTO);

        userService.updateById(user);

        return ResponseEntity.ok(userService.convertToUserResponseDto(user));
    }

    @DeleteMapping("/{id}")
    @ApiOperation(value = "删除用户", notes = "删除指定用户")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteUser(
            @ApiParam(value = "用户ID", required = true, example = "1")
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id) {
        userService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @ApiOperation(value = "搜索用户", notes = "根据关键字搜索用户")
    public ResponseEntity<List<UserResponseDTO>> searchUsers(
            @ApiParam(value = "搜索关键字", required = true)
            @RequestParam String keyword) {
        List<UserResponseDTO> users = userService.searchUsers(keyword);
        return ResponseEntity.ok(users);
    }
}