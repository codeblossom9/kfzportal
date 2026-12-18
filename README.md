# kfzportal

Online-Abschluss für eine fiktive Kfz-Versicherung: Tarif berechnen, Vertrag abschließen, eVB-Nummer erhalten.
Portfolio-Projekt mit Spring Boot, PostgreSQL, Liquibase und Docker.

## Starten

- `docker compose up --build`
- API: http://localhost:8080
- Swagger-UI: http://localhost:8080/swagger-ui.html
- Health-Check: http://localhost:8080/actuator/health

## Tests

Im Ordner `vertrag-service`: `./mvnw test` (33 Testfälle)

## API

| Methode | Pfad | Antwort |
| --- | --- | --- |
| POST | /api/kfz/tarife/berechnen | 200 oder 400 |
| POST | /api/kfz/vertraege | 201 mit Location, 400 oder 422 |
| GET | /api/kfz/vertraege/{vertragsnummer} | 200 oder 404 |

## Entscheidungen

- Der Server rechnet den Beitrag. Das Frontend schickt nur die Tarifmerkmale.
- Fachliche Regeln als 422, Eingabefehler als 400, einheitlich als ProblemDetail (RFC 9457).
- Eigene Annotation `@Iban` mit Prüfziffer nach Modulo 97.
- `Clock` als Bean, damit Regeln mit „heute“ testbar sind.
- Liquibase statt `ddl-auto=update`. Hibernate prüft nur (`validate`).
- Records als DTOs. IBAN und Geburtsdatum stehen nie in einer Antwort.

## Nächste Schritte

- Kubernetes (kind), Testcontainers und GitHub Actions
- Angular-Frontend mit Tarifrechner und Abschlussstrecke
- Kafka-Event `VertragAbgeschlossen`, ein police-service erstellt die Police als PDF
- Deployment auf AWS

Alle Klassen, Faktoren und Beiträge sind erfunden.