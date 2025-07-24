package video.mapper;

import org.apache.ibatis.annotations.Param;
import video.entity.UserAmount;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
public interface UserAmountMapper extends BaseMapper<UserAmount> {

   Integer deleteUserAmountByUser(@Param("nameList") List<String> nameList);
}
