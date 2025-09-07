# Usando imagem base do OpenJDK 21
FROM eclipse-temurin:21-jdk-jammy

# Diretório dentro do container
WORKDIR /app

# Copia o jar da aplicação para dentro do container
COPY target/*.jar app.jar

# Expõe a porta que o Spring Boot usa
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java","-jar","app.jar"]