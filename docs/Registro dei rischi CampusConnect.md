# Registro dei rischi: CampusConnect

## Rischi

| Rischio | Probabilità | Impatto | Priorità |
| --- | --- | --- | --- |
| Stime ottimistiche dei tempi per l'implementazione del codice partendo dai diagrammi | Alta | Medio | 1 |
| Utilizzo di una tecnologia nuova (Springboot)| Alta | Medio | 2 |
| Rischio di accesso a dati altrui | Alta | Alto | 3 |
| Overimplementazione | Alta | Basso | |
| Git non disponibile (down) | Bassa | Alto |  |
| Componente del gruppo non disponibile | Bassa | Medio |  |
| Risposta non immediata via mail | Media | Basso |  |
| Gestione delle password nel database sbagliata| Bassa | Alto |  |

## Contromisure per i rischi principali

| Priorità | Rischio | Contromisura | Responsabile |
| --- | --- | --- | --- |
| 1 | Stime ottimistiche dei tempi per l'implementazione del codice partendo dai diagrammi | Stand-up fissi, margine nel piano e priorità al codice rispetto alla documentazione | B |
| 2 | Utilizzo di una tecnologia nuova (Springboot) | Prototipo e pair programming, affiancando un programmatore con più esperienza ad uno con meno esperienza (sempre) | A |
| 3 | Rischio di accesso a dati altrui| Dopo auth, verifica continua dei contenuti che un utente può visualizzare e con cui può interagire | A |
