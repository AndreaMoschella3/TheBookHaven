# The Book Haven API

The Book Haven e una REST API costruita con Spring Boot per la gestione di una libreria digitale. Il progetto nasce come esercizio pratico per consolidare le basi di Spring Boot, Spring Data JPA, validazione dei dati e gestione centralizzata degli errori.

## Stack tecnologico

- Java 21
- Spring Boot 3.2
- Spring Web
- Spring Data JPA
- H2 Database
- Jakarta Validation
- Lombok
- Maven
- Springdoc OpenAPI

## Architettura

Il progetto segue una struttura a livelli:

- `controller`: espone gli endpoint REST
- `service`: contiene la logica applicativa
- `repository`: gestisce l'accesso ai dati
- `dto`: definisce i payload di input
- `exception`: centralizza la gestione degli errori

## Funzionalita principali

- creazione e lettura degli autori
- creazione dei libri con associazione obbligatoria a un autore esistente
- ricerca dei libri per titolo
- validazione dei dati in ingresso
- gestione centralizzata degli errori HTTP

## Avvio del progetto

### Requisiti

- Java 21

### Esecuzione

1. Clona il repository:

```bash
git clone https://github.com/tuo-username/TheBookHaven.git
cd TheBookHaven
```

2. Avvia l'applicazione:

```bash
./mvnw spring-boot:run
```

Su Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

L'API sara disponibile su `http://localhost:8080`.

## Documentazione API

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console`

Parametri H2 di default:

- JDBC URL: `jdbc:h2:mem:thebookhaven`
- username: `sa`
- password: vuota

## Endpoint principali

### Autori

- `GET /autori/tutti`
- `POST /autori/aggiungi`

Esempio body:

```json
{
  "nome": "Dante Alighieri",
  "nazione": "Italia"
}
```

### Libri

- `GET /libri/tutti`
- `GET /libri/cerca?titolo=divina`
- `POST /libri/aggiungi`

Esempio body:

```json
{
  "titolo": "Divina Commedia",
  "isbn": "9788806229640",
  "autoreId": 1
}
```

## Stato del progetto

Questo repository e pensato come progetto didattico, ma segue convenzioni abbastanza vicine a quelle di un piccolo backend reale: separazione dei layer, validazione dei payload e gestione esplicita dei casi di errore.
