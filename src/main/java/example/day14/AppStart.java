package example.day14;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
// DB 자동 설정을 제외하는 옵션 추가
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class AppStart {
    public static void main(String[] args) {
        SpringApplication.run(AppStart.class, args);
    }
}