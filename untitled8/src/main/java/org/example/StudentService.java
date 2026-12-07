
package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.DisposableBean;

public class StudentService implements BeanNameAware, InitializingBean, DisposableBean {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        System.out.println("DI");
        this.repo = repo;
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("BeanName: " + name);
    }

    @PostConstruct
    public void init() {
        System.out.println("@PostConstruct");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("afterPropertiesSet");
    }

    public void customInit() {
        System.out.println("Custom Init Method");
    }

    public void createStudent(String name) {
        Student student = new Student(name);
        repo.save(student);
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("@PreDestroy");
    }

    @Override
    public void destroy() {
        System.out.println("DisposableBean destroy()");
    }

    public void customDestroy() {
        System.out.println("Custom Destroy Method");
    }
}
