package work.qimi.youlai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@ConfigurationPropertiesScan
public class YoulaiApplication {

    public static void main(String[] args) {
        SpringApplication.run(YoulaiApplication.class, args);
        System.out.println("启动成功");
    }

}
