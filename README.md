# ZooApp
Ein einfaches Java-Projekt zur Verwaltung von Tieren in einem Zoo.  
Dieses Projekt demonstriert:
- Verwendung von abstrakten Klassen (`Animal`)
- Vererbung (`Dog`, `Cat`)
- Polymorphismus (`speak()`-Methode)
- Maven als Build-Tool
- JUnit 5 für Unit-Tests

## Projektstruktur
zooapp/
 ├── pom.xml
 └── src/
      ├── main/java/de/pascalschwenke/zooapp/
      │    ├── Animal.java
      │    ├── Dog.java
      │    ├── Cat.java
      │    └── Zoo.java
      └── test/java/de/pascalschwenke/zooapp/
           └── ZooTest.java

## Installation & Build
**Voraussetzungen:**
- Java 23
- Maven installiert (`mvn -v` prüfen)

**Projekt kompilieren:**
mvn compile

**Tests ausführen:**
mvn test

**JAR-Datei erstellen:**
mvn package

Die JAR liegt danach im `target`-Ordner.

## Features
- Tiere hinzufügen (`Zoo.addAnimal()`)
- Alle Tiere sprechen lassen (`Zoo.makeAllSpeak()`)
- Validierung: Name darf nicht leer sein, Alter ≥ 0
- JUnit-Tests für Validierung und Methoden

## Tests
Beispiele:
- Ungültige Eingaben werfen `IllegalArgumentException`
- `makeAllSpeak()` gibt erwartete Ausgabe zurück

## Abhängigkeiten
- [JUnit 5](https://junit.org/junit5/) für Tests