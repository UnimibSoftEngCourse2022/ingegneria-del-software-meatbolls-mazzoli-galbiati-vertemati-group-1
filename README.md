# CampusConnect


Piattaforma sociale per studenti universitari per condividere risorse ed eventi e creare gruppi di studio.

Progetto d'esame di Ingegneria del software, Università di Milano-Bicocca, A.A. 2026/27.

> **Stato:** in fase di avvio. Le funzionalità elencate sotto sono pianificate, non ancora implementate. I comandi di build e avvio valgono una volta inizializzato il progetto Maven. Tutto il progetto è ancora in fase di definizione e potrebbe quindi risultare instabile.

<!-- TODO: aggiungere i badge di GitHub Actions e SonarCloud -->

## Cosa si può fare

- Registrazione, login, logout, corsi e interessi da elenchi predefiniti
- Gestione del profilo, modifica ed eliminazione
- Consultare il calendario e l'occupazione degli spazi, iscriversi e annullare l'iscrizione; per l'organizzatore creare, modificare e annullare eventi
- Creare un gruppo e invitare studenti; il capo gruppo può modificarlo, eliminarlo e rimuovere membri
- Visualizzare temi, partecipare alle discussioni e creare post sul forum
- Notifiche in-app per inviti, modifiche agli eventi, risposte e nuovi post
- Ricercare studenti e gruppi per nome, corso e interesse
- Segnalazione di studenti, post e discussioni; gestione da parte dell'Admin


## Stack tecnologico

- **Linguaggio e framework:** Java 21, Spring Boot 3
- **Build:** Maven
- **Database:** MongoDB (Spring Data MongoDB)
- **Sicurezza:** Spring Security, Bean Validation
- **Front-end:** Thymeleaf e Tailwind CSS
- **Test e qualità:** JUnit 5, SonarCloud
- **CI:** GitHub Actions
- **Esecuzione:** Docker Compose

## Installazione ed esecuzione

### Prerequisiti

- Git
- [Docker](https://docs.docker.com/get-docker/) con Docker Compose
- Per lo sviluppo senza container dell'applicazione: JDK 21 e Maven 3.9+

> Durante il primo avvio, avviene anche il seed del DB per fornire tabelle riempite e testare le funzionalità.

### Clonare il repository

```bash
git clone https://github.com/UnimibSoftEngCourse2022/ingegneria-del-software-meatbolls-mazzoli-galbiati-vertemati-group-1.git
cd ingegneria-del-software-meatbolls-mazzoli-galbiati-vertemati-group-1
```

### Avvio con Docker Compose (consigliato)

```bash
docker compose up --build
```

L'applicazione è disponibile su <http://localhost:8080>.

Per fermarla:

```bash
docker compose down
```

### Avvio in locale con Maven

Avviare solo il database, poi l'applicazione:

```bash
docker compose up -d mongo
mvn spring-boot:run
```

Per la configurazione locale, partire da `application-example.properties`. Non inserire nel repository password o chiavi reali.

## Documentazione

| Documento | Percorso |
|---|---|
| Relazione e diagrammi UML | _da definire_ |
| Accordo di gruppo | `docs/ACCORDO_DI_GRUPPO.md` |
| Registro dei rischi | _da definire_ |
| Uso dell'AI | `docs/USO_AI.md` |

## Gruppo

| Componente | Nome |
|---|---|
| A | Mazzoli |
| B | Vertemati |
| C | Galbiati |
