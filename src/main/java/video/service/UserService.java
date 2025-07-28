package video.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import video.dto.request.UserQuery;
import video.dto.response.UserResponseDTO;
import video.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
public interface UserService extends IService<User> {

    IPage<User> pageUsers(Integer pageNum, Integer pageSize);

    IPage<User> pageUsersWithCondition(Integer pageNum, Integer pageSize, UserQuery query, List<OrderItem> orderItems);

    IPage<User> pageUsersCustom(Integer pageNum, Integer pageSize, Integer status);

    List<UserResponseDTO> searchUsers(String keyword);
}