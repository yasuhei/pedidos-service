# pedidos-service

Serviço de pedidos desenvolvido com Spring Boot, Java 21 e PostgreSQL.

Configure um banco PostgreSQL local chamado `pedidos` e defina a variável de
ambiente `DB_PASSWORD` com a senha do usuário `admin`. A conexão e a porta do
serviço podem ser ajustadas em `src/main/resources/application.properties`.

Para iniciar a aplicação no Windows:

```powershell
.\gradlew.bat bootRun
```
