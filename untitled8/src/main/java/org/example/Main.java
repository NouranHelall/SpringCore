package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

public class Main {

    public static void main(String[] args) {

//        StudentRepository repository = new StudentRepository();
//
//        StudentService service = new StudentService(repository);
//
//        StudentController controller = new StudentController(service);
//
//        controller.createStudent("Nouran");

//        var appco = new GenericApplicationContext();
//        appco.registerBean("controller", StudentController.class);
//        appco.registerBean("service", StudentService.class);
//        appco.registerBean("repo", StudentRepository.class);
//        appco.refresh();
//        StudentController studentController = appco.getBean("controller" , StudentController.class);
//        StudentService studentService = appco.getBean("service" , StudentService.class);
//        StudentRepository studentRepository = appco.getBean("repo" , StudentRepository.class);
//        System.out.println(studentController);
//        System.out.println(studentService);
//        System.out.println(studentRepository);

//        var context = new ClassPathXmlApplicationContext("beans.xml");
//
//        StudentController controller =
//                context.getBean("studentController", StudentController.class);
//
//        controller.createStudent("Nouran");
//
//        context.close();

        var context = new ClassPathXmlApplicationContext("beans.xml");

        MessageService service =
                context.getBean("messageService", MessageService.class);

        service.send("Hello Nouran");

        context.close();
    }
}