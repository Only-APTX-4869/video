package video;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
//扫描mapper接口指定的包
@MapperScan("video.mapper")
public class VideoSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(VideoSpringBootApplication.class, args);
    }

}
