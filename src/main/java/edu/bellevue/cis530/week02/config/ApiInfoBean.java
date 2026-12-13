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

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/*Demonstrates Spring Bean scope and
 * lifecycle behavior.*/
@Component
/*Instructs Spring to create a new instance each time
 * the bean is requested from the container.*/
@Scope("prototype")
public class ApiInfoBean {

    /*Executed after Spring creates and initializes
     * an instance of the bean.*/
    @PostConstruct
    public void init() {
        System.out.println("ApiInfoBean initialized.");
    }

    /*Lifecycle callback intended to execute
     * before the bean is destroyed.*/
    @PreDestroy
    public void destroy() {
        System.out.println("ApiInfoBean destroyed.");
    }
}
