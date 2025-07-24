package video.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import video.service.impl.UserServiceImpl;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserServiceImpl userService;

    @DeleteMapping("deleteUserByIds")
    public Object deleteUserByIds(@RequestParam(value = "ids") String ids) {
        return userService.deleteUserByIds(ids);
    }

}
