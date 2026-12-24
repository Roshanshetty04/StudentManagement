FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/ROOT

COPY src/main/webapp /usr/local/tomcat/webapps/ROOT

COPY src/main/java /tmp/java-src

EXPOSE 8080
