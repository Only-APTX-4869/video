package video.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import video.dto.response.TaskLawsVo;
import video.service.TaskInfoService;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author czh
 * @since 2025-10-01
 */
@RestController
@RequestMapping("/task")
public class TaskInfoController {

    @Resource
    private TaskInfoService taskInfoService;

    /**
     * 根据方案id分组 查询条令平均分
     */
    @GetMapping("/getLaws")
    public List<TaskLawsVo> getLaws() {
        return taskInfoService.getLaws();
    }
}
