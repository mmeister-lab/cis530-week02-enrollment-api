/*
 * Bellevue University. (n.d.). Assignment 2.2 -
 * Student Enrollment REST API.
 * CIS 530 - Server-Side Development.
 *
 * Reference:
 * Ullenboom, C. (2025). Spring Boot 3 and Spring
 * Framework 6: The comprehensive guide to modern
 * Java development. Packt Publishing.
 *
 * Developed by M. Meister, 2026.
 */

package edu.bellevue.cis530.week02.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

/*Demonstrates prototype bean scope and
 * Spring Bean lifecycle behavior.*/
@Component
public class BeanLifecycleDemo implements CommandLineRunner {

    /*Reference to the Spring application context.*/
    private final ConfigurableApplicationContext context;

    /*Constructor dependency injection provides
     * access to the Spring application context.*/
    public BeanLifecycleDemo(ConfigurableApplicationContext context) {
        this.context = context;
    }

    /*Executed during application startup.*/
    @Override
    public void run(String... args) {

        /*Request two instances of the prototype bean.*/
        ApiInfoBean bean1 = context.getBean(ApiInfoBean.class);
        ApiInfoBean bean2 = context.getBean(ApiInfoBean.class);

        /*Compare the object references to demonstrate
         * that prototype scope creates separate instances.*/
        System.out.println("Same bean instance: " + (bean1 == bean2));

        /*Display the hash codes of the two bean instances
         * to demonstrate prototype bean scope.*/
        System.out.println("ApiInfoBean 1 hashCode: " + bean1.hashCode());
        System.out.println("ApiInfoBean 2 hashCode: " + bean2.hashCode());

        /*Explicitly initiate destruction of the prototype
         * beans because Spring does not automatically
         * manage their destruction lifecycle.*/
        context.getBeanFactory().destroyBean(bean1);
        context.getBeanFactory().destroyBean(bean2);
    }
}
