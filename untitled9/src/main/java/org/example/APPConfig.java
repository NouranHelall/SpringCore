
package org.example;

import org.example.repo.Reposaitry;
import org.example.service.Services;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
//        useDefaultFilters = false,
//        basePackageClasses = Main.class,
//        includeFilters = {
//                @ComponentScan.Filter(
//                        type = FilterType.ANNOTATION,
//                        classes = MyService.class
//        basePackageClasses = Main.class,
//        includeFilters = {
//                @ComponentScan.Filter(
//                        type = FilterType.ASSIGNABLE_TYPE,
//                        classes = Reposaitry.class
//
//)
        basePackageClasses = Main.class,
        excludeFilters = {
                @ComponentScan.Filter(
                        type = FilterType.ASSIGNABLE_TYPE,
                        classes = Reposaitry.class

                )


//                basePackageClasses = Main.class,
//        excludeFilters = {
//                        @ComponentScan.Filter(
//                                type = FilterType.ANNOTATION,
//                                classes = MyService.class
//                        )

        }
)
public class APPConfig {

    @Bean
    public Test test() {
        return new Test();
    }
}
