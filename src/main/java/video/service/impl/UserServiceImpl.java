package video.service.impl;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import video.entity.User;
import video.mapper.UserAmountMapper;
import video.mapper.UserMapper;
import video.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import video.util.Result;

import java.util.Arrays;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author czh
 * @since 2025-07-13
 */
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserAmountMapper userAmountMapper;

    @Transactional
    public Object deleteUserByIds(String ids){

        List<Integer> idList =  Arrays.stream(ids.split(",")).map(s -> Integer.parseInt(s.trim())).toList();

        Integer i = userMapper.deleteUserByIds(idList);
        log.info("操作user表记录条数:"+ i);

        List<User> userList = userMapper.selectBatchIds(idList);

        List<String> nameList = userList.stream().map(User::getName).toList();

        Integer i1 = userAmountMapper.deleteUserAmountByUser(nameList);
        log.info("操作userAmount表记录条数:" + i1);

        return Result.success();
    }
}
