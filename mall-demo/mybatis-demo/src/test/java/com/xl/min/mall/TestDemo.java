package com.xl.min.mall;

import com.xl.min.mall.demo.MybatisDemoApplication;
import com.xl.min.mall.demo.entity.User;
import com.xl.min.mall.demo.mapper.UserMapper;
import lombok.extern.log4j.Log4j2;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = MybatisDemoApplication.class)
@Slf4j
public class TestDemo {

    @Autowired
    private UserMapper userMapper;

    @Test
    void testCRUD(){
        User user = new User();
        user.setUsername("xl");
        user.setPassword("123456");
        userMapper.insert(user);
        log.info("插入数据成功: {}",user);

        log.info("查询数据：{}",userMapper.selectById(user.getId()));

        user.setUsername("xl1");
        log.info("更新数据：{}",userMapper.updateById(user));

        log.info("删除数据：{}", userMapper.deleteById(user.getId()));
    }

}
