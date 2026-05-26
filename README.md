# HouseStats – Flink Table API i SQL

Projekt warsztatowy towarzyszący kursowi **BigData – Flink Table API i SQL**.

Aplikacja przetwarza strumień zdarzeń punktacji domów z Hogwartu,
wykorzystując Apache Flink 2.2.0 w wariantach Table API (Java) i Flink SQL.

---

## Wymagania

- Java 11 lub nowsza
- Maven 3.8+
- IntelliJ IDEA
- Docker z uruchomionym środowiskiem [BigData26](https://github.com/BigDataKJCourses/BigData26)

---

## Uruchomienie środowiska

```bash
cd ~/BigData26
docker compose --profile kafka --profile flink up -d --scale flink-taskmanager=2
```

Flink Web UI dostępny pod adresem: `http://<adres-maszyny>:8081`

---

## Pobranie projektu

```bash
git clone <adres-repozytorium>
cd FlinkIntroTableAPI
```

---

## Budowanie

```bash
mvn clean package
```

Zbudowany JAR: `target/house-stats-flink-1.0-SNAPSHOT.jar`

---

## Uruchamianie

### Z IntelliJ IDEA (lokalnie)

Włącz profil Maven `local` przed uruchomieniem:

1. Otwórz panel **Maven** (prawy pasek boczny)
2. Rozwiń **Profiles** i zaznacz `local`
3. Uruchom klasę `HouseStatsApp` standardowo przez `Run`

### Na klastrze Flink

```bash
docker cp target/house-stats-flink-1.0-SNAPSHOT.jar flink-jobmanager:/tmp/

docker exec -it flink-jobmanager \
  ./bin/flink run /tmp/house-stats-flink-1.0-SNAPSHOT.jar
```

---

## Schemat danych wejściowych

Temat Kafki: `kafka-input`, format: JSON

| Pole        | Typ    | Opis                          |
|-------------|--------|-------------------------------|
| `house`     | STRING | Nazwa domu (np. Gryffindor)   |
| `character` | STRING | Postać zdobywająca punkty     |
| `score`     | INT    | Liczba zdobytych punktów      |
| `ts`        | –      | Pobierany z metadanych Kafki  |

---

## Struktura projektu

```
src/main/java/org/example/flink/
├── HouseStatsApp.java       # Główna klasa aplikacji
└── model/
└── HouseEvent.java      # Model danych wejściowych
```
---

*© 2026 Krzysztof Jankiewicz*