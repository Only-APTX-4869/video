package video.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import video.dto.request.UserCreateDTO;
import video.dto.request.UserQuery;
import video.dto.request.UserUpdateDTO;
import video.dto.response.UserResponseDTO;
import video.entity.User;
import video.mapper.UserMapper;
import video.service.UserService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService{

     final ModelMapper modelMapper;

    /**
     * 基础分页查询
     */
    @Override
    public IPage<User> pageUsers(Integer pageNum, Integer pageSize) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return baseMapper.selectPage(page, null);
    }

    /**
     * 带条件的分页查询
     */
    @Override
    public IPage<User> pageUsersWithCondition(Integer pageNum, Integer pageSize, UserQuery query,List<OrderItem> orderItems) {

        Page<User> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotBlank(query.getName()), User::getName, query.getName())
                .eq(query.getStatus() != null, User::getStatus, query.getStatus())
                .ge(query.getStartAt() != null, User::getCreateAt, query.getStartAt())
                .le(query.getEndAt() != null, User::getCreateAt, query.getEndAt());

        // 排序
        if (orderItems != null && !orderItems.isEmpty()) {
            page.addOrder(orderItems);
        }

        return baseMapper.selectPage(page, wrapper);
    }

    /**
     * 使用自定义SQL的分页查询
     */
    @Override
    public IPage<User> pageUsersCustom(Integer pageNum, Integer pageSize, Integer status) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return baseMapper.selectPageVo(page, status);
    }

    @Override
    public List<UserResponseDTO> searchUsers(String keyword) {
        return null;
    }

    public UserServiceImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public User convertToUserCreateEntity(UserCreateDTO userDto) {
        return modelMapper.map(userDto, User.class);
    }
    public UserResponseDTO convertToUserResponseDto(User user) {
        return modelMapper.map(user, UserResponseDTO.class);
    }

    public User convertToUserUpdateEntity(UserUpdateDTO userDto) {
        return modelMapper.map(userDto, User.class);
    }

    public List<UserResponseDTO> convertToDtoList(List<User> users) {
        return users.stream()
                .map(user -> modelMapper.map(user, UserResponseDTO.class))
                .collect(Collectors.toList());
    }




}
