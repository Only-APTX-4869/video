package video.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import video.dto.response.TaskLawsVo;
import video.entity.TaskInfo;
import video.mapper.TaskInfoMapper;
import video.service.TaskInfoService;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author czh
 * @since 2025-10-01
 */
@Service
public class TaskInfoServiceImpl extends ServiceImpl<TaskInfoMapper, TaskInfo> implements TaskInfoService {

    /**
     * @return
     */
    @Resource
    private TaskInfoMapper taskInfoMapper;

    @Override
    public List<TaskLawsVo> getLaws() {
        return taskInfoMapper.getLaws();
    }
}
