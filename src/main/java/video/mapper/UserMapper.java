package video.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;
import video.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
public interface UserMapper extends BaseMapper<User> {

    // 自定义复杂分页查询
    IPage<User> selectPageVo(IPage<User> page, @Param("status") Integer status);
}
