package woojik.drinkitup;

import org.springframework.boot.SpringApplication;

public class TestDrinkItUpApplication {

    public static void main(String[] args) {
        SpringApplication.from(DrinkItUpApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
