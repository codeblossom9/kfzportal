# kfzportal

Webanwendung für den Online-Abschluss einer Kfz-Versicherung: Tarif berechnen, Vertrag abschließen und sofort die eVB-Nummer für die Zulassungsstelle erhalten.

## Funktionen

- Tarifrechner in drei Schritten (Fahrzeug, Fahrer, Schutz), der Preis aktualisiert sich bei jeder Eingabe
- Beitragsberechnung aus Fahrzeugklasse, Fahrleistung, Postleitzahl (Regionalklasse), SF-Klasse, Fahrerkreis, Deckung, Selbstbeteiligung und Zahlweise
- Online-Abschluss mit persönlichen Daten, Kennzeichen und IBAN (Prüfziffer nach Modulo 97)
- Fachliche Regeln: Versicherungsbeginn nicht in der Vergangenheit, Mindestalter 18, Fahrer unter 25 nur mit passendem Fahrerkreis
- Nach dem Abschluss: Vertragsnummer und eVB-Nummer, der Vertrag lässt sich später über seine Nummer wieder aufrufen
- Fehlermeldungen direkt am Eingabefeld, auch wenn das Backend die Eingabe ablehnt

## Technik

| Bereich | Technik |
|---|---|
| Backend | Java 21, Spring Boot 4, Spring Data JPA, Bean Validation |
| Datenbank | PostgreSQL 17, Liquibase |
| Frontend | Angular 22, TypeScript, Reactive Forms, RxJS, Signals |
| Tests | JUnit, Vitest, Angular TestBed mit HttpTestingController |
| Betrieb | Docker, Docker Compose, nginx |
| API | REST, OpenAPI mit Swagger UI, Fehler als ProblemDetail nach RFC 9457 |

## Aufbau

```
Browser ──► frontend (nginx) ──/api──► vertrag-service (Spring Boot) ──► db (PostgreSQL)
            Port 8000                  Port 8080
```

nginx liefert die Angular-App aus und leitet alle Anfragen unter `/api` an das Backend weiter. Der Browser spricht so nur mit einer Adresse.

## Starten

Voraussetzung: Docker Desktop.

```bash
git clone https://github.com/codeblossom9/kfzportal.git
cd kfzportal
docker compose up -d --build
```

Danach läuft das Portal unter http://localhost:8000, die API-Dokumentation unter http://localhost:8080/swagger-ui.html.

Beenden mit `docker compose down`. Die Daten bleiben dabei erhalten.

## Entwickeln

Datenbank in Docker, Backend aus der IDE oder mit Maven:

```bash
docker compose up -d db
cd vertrag-service
./mvnw spring-boot:run
```

Frontend mit Live-Reload unter http://localhost:4200. Anfragen an `/api` leitet der Dev-Server an Port 8080 weiter:

```bash
cd frontend
npm install
npm start
```

Tests:

```bash
cd vertrag-service && ./mvnw test
cd frontend && npx ng test --watch=false
```

## API

| Methode | Pfad | Beschreibung |
|---|---|---|
| POST | `/api/kfz/tarife/berechnen` | Beitrag für eine Tarifanfrage berechnen |
| POST | `/api/kfz/vertraege` | Vertrag abschließen, Antwort 201 mit `Location` |
| GET | `/api/kfz/vertraege/{vertragsnummer}` | Vertrag abrufen |

Fehler kommen als ProblemDetail: 400 bei ungültigen Eingaben (mit `feldfehler` pro Feld), 404 bei unbekannter Vertragsnummer, 422 bei verletzten fachlichen Regeln.

## Projektstruktur

```
kfzportal/
├── vertrag-service/     Backend (Spring Boot)
├── frontend/            Frontend (Angular) mit Dockerfile und nginx.conf
└── docker-compose.yml   startet Datenbank, Backend und Frontend
```

## Hinweis

Tarife und Faktoren sind frei erfunden und dienen nur der Demonstration.