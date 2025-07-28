package video.service;

import com.baomidou.mybatisplus.extension.service.IService;
import video.dto.response.TaskLawsVo;
import video.entity.TaskInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author czh
 * @since 2025-10-01
 */
public interface TaskInfoService extends IService<TaskInfo> {

    List<TaskLawsVo> getLaws();
}
