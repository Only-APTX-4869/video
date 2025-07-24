package video.config;

/**
 * @Description:MyBatisPlus 根据数据库表自动生成代码器
 * @Author:Administrator
 * @Create 2025/7/13
 */

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.util.Collections;

public class CodeGenerator {
    public static void main(String[] args) {
        FastAutoGenerator.create(
                        "jdbc:mysql://localhost:3306/mybatis_plus?useSSL=false&serverTimezone=UTC",
                        "root",
                        "123456"
                )
                .globalConfig(builder -> {
                    builder
                            .outputDir(System.getProperty("user.dir") + "/src/main/java") // 输出目录
                            .author("czh")                                         // 作者
                            .enableSwagger()                                            // 开启 Swagger
                            .enableKotlin();                                            // 覆盖已生成文件
                })
                .packageConfig(builder -> {
                    builder
                            .parent("")                                 // 父包名
                            .entity("entity")                                          // Entity 包名
                            .service("service")                                       // Service 包名
                            .serviceImpl("service.impl")                               // ServiceImpl 包名
                            .mapper("mapper")                                         // Mapper 包名
                            .controller("controller")                                 // Controller 包名
                            .pathInfo(Collections.singletonMap(
                                    OutputFile.xml,
                                    System.getProperty("user.dir") + "/src/main/resources/mapper"  // XML 文件路径
                            ));
                })
                .strategyConfig(builder -> {
                    builder
                            .addInclude("user", "user_amount")                             // 要生成的表名
                            .addTablePrefix("t_", "sys_")                            // 过滤表前缀

                            // Entity 策略
                            .entityBuilder()
                            .enableLombok()                                          // 使用 Lombok
                            .enableTableFieldAnnotation()                             // 字段注解
                            .versionColumnName("version")                            // 乐观锁字段
                            .logicDeleteColumnName("deleted")                        // 逻辑删除字段

                            // Service 策略
                            .serviceBuilder()
                            .formatServiceFileName("%sService")                      // 服务接口命名格式
                            .formatServiceImplFileName("%sServiceImpl")

                            // Mapper 策略
                            .mapperBuilder()
                            .enableBaseResultMap()                                   // 生成 ResultMap
                            .enableBaseColumnList();                                 // 生成 ColumnList
                })
                .templateEngine(new FreemarkerTemplateEngine())                  // 使用 Freemarker
                .execute();
    }
}