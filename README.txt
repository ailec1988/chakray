Pre-requisitos:
1- Java SDK21
2- Maven 3.9.13
Observacion:
Maven debe estar registrado en las variables de ambiente
MAVEN_HOME y %MAVEN_HOME%\bin en el PATH

Para ejecutar localmente el proyecto
mvn spring-boot:run

Para hacer builder del dockerfile
docker build -t chakray-api:latest .

Para ejecutar el docker
docker run -p 8080:8080 chakray-api:latest

Cargar Postman collection con Postman o similar