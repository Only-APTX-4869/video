package video.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import video.dto.response.TaskLawsVo;
import video.entity.TaskInfo;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author czh
 * @since 2025-10-01
 */
public interface TaskInfoMapper extends BaseMapper<TaskInfo> {
    List<TaskLawsVo> getLaws();
}
