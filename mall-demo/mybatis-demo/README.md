# Spring Boot 整合 MyBatis-Plus
本文档介绍如何在 Spring Boot 中快速整合 MyBatis-Plus，包括依赖引入、数据源配置、MyBatis-Plus 配置、Mapper 使用及测试。
## 1. 引入依赖
```XML
<dependencies>
    <!-- Spring Boot Starter web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <!-- MyBatis-Plus Starter -->
    <dependency>
        <groupId>com.baomidou</groupId>
        <artifactId>mybatis-plus-boot-starter</artifactId>
        <version>3.5.5</version>
    </dependency>

    <!-- MySQL 驱动 -->
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- Lombok（简化实体类） -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

## 2. 配置数据源和MyBatis-Plus
在 application.yml 中配置数据源和 MyBatis-Plus：

```YML
# 配置数据源
spring:
    datasource:
        driver-class-name: com.mysql.cj.jdbc.Driver
        url: jdbc:mysql://localhost:3306/testdb?useSSL=false&characterEncoding=utf8&serverTimezone=Asia/Shanghai
        username: root
        password: 123456

# 配置 MyBatis-Plus
mybatis-plus:
    mapper-locations: classpath*:mapper/**/*.xml # 指定 Mapper文件位置
    type-aliases-package: com.example.entity  # 指定实体类包名
    configuration:
        map-underscore-to-camel-case: true   # 开启下划线转驼峰
        log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 控制台打印 SQL
```

## 3. 启动类配置
在启动类上加上 @MapperScan，扫描 Mapper 接口。mapper层就不需要注解
```JAVA
@SpringBootApplication
@MapperScan("com.example.mapper")
public class MybatisPlusApplication {
    public static void main(String[] args) {
        SpringApplication.run(MybatisPlusApplication.class, args);
    }
}
```
## 4. 创建实体类
```JAVA
@Data
public class User {
    private Long id;
    private String name;
    private Integer age;
}
```
## 5. 创建 Mapper 接口
```JAVA
public interface UserMapper extends BaseMapper<User> {
}
```
## 6. 使用
创建 UserService 接口，并实现类：
```JAVA
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public List<User> list() {
        return userMapper.selectList(null);
    }
}
```
