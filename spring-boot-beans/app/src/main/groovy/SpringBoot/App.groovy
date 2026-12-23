package SpringBoot

import SpringBoot.bean.UserConfig
import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.context.annotation.ImportResource

@SpringBootApplication
@ImportResource("classpath:applicationContext.xml")
class App {

    static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(App.class, args)

        UserConfig userConfig =
                context.getBean("userConfigBean", UserConfig.class)

        println(userConfig)
    }
}