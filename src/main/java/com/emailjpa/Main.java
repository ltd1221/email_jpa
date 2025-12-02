package com.emailjpa;

import org.apache.catalina.startup.Tomcat;
import java.io.File;

public class Main {

    public static void main(String[] args) throws Exception {

        // Render sẽ truyền PORT qua biến môi trường
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);
        tomcat.getConnector(); // Tạo connector mặc định

        // Trỏ đến thư mục webapp
        File webappDir = new File("src/main/webapp");
        tomcat.addWebapp("", webappDir.getAbsolutePath());

        System.out.println("Starting server on port " + port);

        tomcat.start();
        tomcat.getServer().await();
    }
}
