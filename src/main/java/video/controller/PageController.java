package video.controller;

/**
 * @Description:页面控制器
 * @Author:Administrator
 * @Create 2025/6/24
 */

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}
