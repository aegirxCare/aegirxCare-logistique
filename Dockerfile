FROM eclipse-temurin:21-jdk-alpine AS build

WORKDIR /build

COPY aegirxCareLogistique.java ./

RUN javac --add-modules jdk.httpserver aegirxCareLogistique.java

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /build/aegirxCareLogistique*.class ./

ENV PORT=8080

EXPOSE 8080

HEALTHCHECK --interval=10s --timeout=3s --start-period=5s --retries=3 \
  CMD wget -q -O /dev/null http://localhost:8080/health || exit 1

CMD ["java", "--add-modules", "jdk.httpserver", "-cp", "/app", "aegirxCareLogistique"]