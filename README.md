# CampusConnect

Piattaforma sociale per studenti universitari per condividere risorse ed eventi e creare gruppi di studio.

Progetto d'esame di Ingegneria del software, Università di Milano-Bicocca, A.A. 2026/27.

> **Stato:** in fase di avvio. Le funzionalità elencate sotto sono pianificate, non ancora implementate. I comandi di build e avvio valgono una volta inizializzato il progetto Maven.

<!-- TODO: aggiungere i badge di GitHub Actions e SonarCloud -->

## Funzionalità

| Area | Cosa si può fare | Priorità | Iterazione |
|---|---|---|---|
| Profili | Registrazione, login, logout, corsi e interessi da elenchi predefiniti | Must | 1 |
| Calendario ed eventi | Consultare il calendario e l'occupazione degli spazi, iscriversi e annullare l'iscrizione; per l'organizzatore creare, modificare e annullare eventi | Must | 1 |
| Gruppi di studio | Creare un gruppo e invitare studenti; il capo gruppo può modificarlo, eliminarlo e rimuovere membri | Must / Should | 1 |
| Forum | Temi, discussioni e post | Should | 2 |
| Notifiche | Notifiche in-app per inviti, modifiche agli eventi, risposte e nuovi post | Should | 2 |
| Ricerca | Studenti e gruppi per nome, corso e interesse | Could | 2 |
| Moderazione | Segnalazione di studenti, post e discussioni; gestione da parte dell'Admin | Nice to have | 2 |
| Privacy | Eliminazione del proprio account (GDPR) | Should | 2 |

### Ruoli

| Ruolo | Descrizione |
|---|---|
| **Studente** | Si registra in autonomia; usa profilo, eventi, gruppi e forum |
| **Capo Gruppo** | Studente che gestisce uno specifico gruppo di studio |
| **Organizzatore** | Persona delegata dall'università (non uno studente) che gestisce gli eventi |
| **Admin** | Gestisce i temi del forum e le segnalazioni |

Solo gli studenti possono registrarsi. Gli account Admin e Organizzatore sono inseriti come dati iniziali o creati dall'Admin.

## Stack tecnologico

- **Linguaggio e framework:** Java 21, Spring Boot 3
- **Build:** Maven
- **Database:** MongoDB (Spring Data MongoDB)
- **Sicurezza:** Spring Security, Bean Validation
- **Front-end:** Thymeleaf e Tailwind CSS
- **Test e qualità:** JUnit 5, Mockito, Testcontainers, JaCoCo, SonarCloud
- **CI:** GitHub Actions
- **Esecuzione:** Docker Compose

## Installazione ed esecuzione

### Prerequisiti

- Git
- [Docker](https://docs.docker.com/get-docker/) con Docker Compose
- Per lo sviluppo senza container dell'applicazione: JDK 21 e Maven 3.9+

### Clonare il repository

```bash
git clone <URL_DEL_REPOSITORY>
cd <CARTELLA_DEL_REPOSITORY>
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

### Utenti di prova

Creati dai dati iniziali al primo avvio.

| Ruolo | Email | Password |
|---|---|---|
| Studente | _da definire_ | _da definire_ |
| Capo Gruppo | _da definire_ | _da definire_ |
| Organizzatore | _da definire_ | _da definire_ |
| Admin | _da definire_ | _da definire_ |

## Test e copertura

```bash
mvn verify
```

I test d'integrazione usano Testcontainers, quindi Docker deve essere in esecuzione.

Il report di copertura JaCoCo si trova in `target/site/jacoco/index.html`. L'obiettivo è almeno il **60% di copertura delle righe** sulla logica applicativa, esclusi interfaccia grafica, configurazione e codice generato.

## Architettura

Architettura a livelli con il dominio al centro:

```
Browser → Security → Controller → Service → Repository → MongoDB
                      (input)     (regole)   (persistenza)
```

Il codice è organizzato per modulo funzionale:

```
<package base>/
├── utenti/
├── gruppi/
├── eventi/
├── forum/
├── notifiche/
├── moderazione/
└── ricerca/
    ├── web/          # controller
    ├── service/      # regole di business
    ├── repository/   # accesso ai dati
    └── domain/       # entità
```

Ogni modulo ha la stessa suddivisione interna. Le dipendenze cicliche tra moduli sono da evitare e la comunicazione avviene tramite eventi di dominio.

Pattern previsti: Observer, State, Strategy, Adapter e Repository. Le motivazioni sono riportate nella relazione.

## Come contribuire

- `main` è protetto e deve essere sempre funzionante.
- Ogni funzionalità si sviluppa in un branch `feature/<nome>`.
- Le pull request sono piccole, con build verde e approvate da una persona diversa dall'autore.
- I commit sono atomici e con messaggi chiari; niente file generati o dell'IDE.
- Ogni regola di business in un service ha il suo test.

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
| A | _da definire_ |
| B | _da definire_ |
| C | _da definire_ |
