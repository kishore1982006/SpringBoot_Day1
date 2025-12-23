package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("javaconfig.xml");
        //System.out.println( "Hello World!" );
        /*Engine e = new Engine();
        e.startEngine();*/
        //Engine en = (Engine) context.getBean("st1");
        //en.startEngine();
        Bike b = (Bike) context.getBean("b1");
        //b.setAge(20);
        //System.out.println(b.getAge());
        //System.out.println(b.getRoll());
        //b.ride();
        b.work();
    }
}
