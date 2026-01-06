# Estágio de Build (Maven)
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Estágio Final (Runtime)
FROM eclipse-temurin:17-jre
WORKDIR /app

# 1. Instalar wget para baixar o agente
RUN apt-get update && apt-get install -y wget && rm -rf /var/lib/apt/lists/*

# 2. Baixar o Java Agent do Datadog
RUN wget -O dd-java-agent.jar 'https://dtdg.co/latest-java-tracer'

# 3. Copiar o JAR da aplicação construída no estágio anterior
COPY --from=build /app/target/datadog-demo-1.0.0.jar app.jar

# 4. Configurar o entrypoint com o agente
ENTRYPOINT ["java", "-javaagent:dd-java-agent.jar", "-jar", "app.jar"]