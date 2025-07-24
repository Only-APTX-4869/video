package video.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import video.entity.User;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
public interface UserMapper extends BaseMapper<User> {

    Integer deleteUserByIds(@Param("idList") List<Integer> idList);
}
