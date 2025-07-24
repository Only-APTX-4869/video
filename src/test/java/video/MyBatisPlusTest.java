package video;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import video.entity.User;
import video.mapper.UserMapper;

import java.util.List;

/**
 * &#064;Description:TODO
 * &#064;Author:Administrator
 * &#064;Create  2025/7/1
 */
@SpringBootTest
public class MyBatisPlusTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testSelectList(){
        List<User> userList = userMapper.selectList(null);
        userList.forEach(System.out::println);
    }
}
