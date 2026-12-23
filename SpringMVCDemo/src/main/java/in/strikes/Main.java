package in.strikes;

import java.io.File;

import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import in.strikes.config.WebConfig;

public class Main {
    public static void main(String[] args) {

        //boiler plate
        Tomcat tomcat = new Tomcat();

        tomcat.setPort(8080);

        tomcat.getConnector();

        String contextPath = "";
        String baseDoc = new File("src/main/webapp").getAbsolutePath();
        
        org.apache.catalina.Context context = tomcat.addContext(contextPath, baseDoc);

        //ioc container
        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class);
        springContext.refresh();

        //disptcher servlet
        DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);
        Tomcat.addServlet(context, "dispatcherServlet", dispatcherServlet);

    }
}
