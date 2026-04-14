package com.loong;
import lombok.extern.slf4j.Slf4j;
import org.springblade.Application;
import org.springblade.common.constant.CommonConstant;
import org.springblade.core.launch.BladeApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Hello world!
 *
 */
@Slf4j
@EnableScheduling
@SpringBootApplication(exclude = {Application.class})
public class App {
    public static void main( String[] args ) {
        BladeApplication.run(CommonConstant.APPLICATION_NAME, App.class, args);
    }
}
