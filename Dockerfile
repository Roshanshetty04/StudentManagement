FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/ROOT

COPY StudentManagement.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
