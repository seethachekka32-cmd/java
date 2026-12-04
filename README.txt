Maven Web Application

Project structure:
MavenWebApplication/
  pom.xml
  src/
    main/
      java/com/example/HelloServlet.java
      webapp/index.html
      webapp/WEB-INF/web.xml

Requirements:
- JDK 17
- Maven
- Apache Tomcat 10.1 (Jakarta Servlet 6.0 compatible)

Build:
  mvn clean package

Deploy:
  Copy target/MavenWebApplication.war to Tomcat's webapps folder,
  start Tomcat, then open:
  http://localhost:8080/MavenWebApplication/

Home page:
  http://localhost:8080/MavenWebApplication/

Servlet:
  http://localhost:8080/MavenWebApplication/hello

Note:
This project uses Jakarta Servlet APIs and is intended for Tomcat 10.1.
