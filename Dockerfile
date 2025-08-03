FROM openjdk:21
COPY target/odilon-mendji.jar odilon-mendji.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/odilon-mendji.jar"]