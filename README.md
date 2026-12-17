# Activité Pratique N°1 – Design Pattern Strategy

> Module Design Patterns – ENSET Mohammedia – Implémentation inspirée du TP
> `TP-Design-Pattern-Strategy` de charly-zoungrana et de la vidéo
> *« Part 2 – Design Patterns – Strategy Pattern »* du Pr. Mohamed YOUSSFI.

## 1. Objectif

Implémenter le patron **Strategy** (famille comportementale, GoF) :

- définir une famille d'algorithmes (`Strategy`, `DefaultStrategy`, `StrategyImpl1..3`) ;
- les encapsuler derrière une interface commune ;
- les rendre interchangeables dynamiquement dans un `Context` ;
- instancier l'implémentation choisie par **réflexion** à partir de son nom complet ;
- mettre les instances en **cache** (`HashMap`) car les stratégies sont sans état.

## 2. Diagramme de classes

![Diagramme de classes](docs/diagramme-classes.png)

| Élément | Rôle |
|---|---|
| `Strategy` | Interface commune à tous les algorithmes (`doOperation()`). |
| `DefaultStrategy`, `StrategyImpl1`, `StrategyImpl2`, `StrategyImpl3` | Implémentations concrètes. |
| `Context` | Détient une `Strategy` (par défaut `DefaultStrategy`) et lui délègue `performOperation()`. |
| `StrategyRegistry` | Charge une classe par réflexion (`Class.forName`), vérifie le contrat et met l'instance en cache. |
| `Main` | Application console interactive. |

Principes respectés : **Open/Closed** (ajouter une stratégie = ajouter une classe),
**composition plutôt qu'héritage**, **inversion de dépendance** (`Context` ne dépend que de `Strategy`).

## 3. Structure du projet

```text
Activite_Pratique_N1_Strategy/
├── pom.xml
├── README.md
├── docs/diagramme-classes.png
└── src
    ├── main/java/ma/enset/strategy
    │   ├── Strategy.java
    │   ├── DefaultStrategy.java
    │   ├── StrategyImpl1.java
    │   ├── StrategyImpl2.java
    │   ├── StrategyImpl3.java
    │   ├── Context.java
    │   ├── StrategyRegistry.java
    │   └── Main.java
    └── test/java/ma/enset/strategy/StrategyTest.java
```

## 4. Exécution

```bash
mvn compile
java -cp target/classes ma.enset.strategy.Main
```

Saisir le nom complet d'une classe (ou `quitter`) :

```text
ma.enset.strategy.StrategyImpl1
ma.enset.strategy.StrategyImpl2
ma.enset.strategy.StrategyImpl1
quitter
```

Trace attendue :

```text
Creation d'un nouvel objet de type ma.enset.strategy.StrategyImpl1
**********************************
++++++++++++++++++++++ Strategy 1 ++++++++++++++++++++++++++
===================================
Reutilisation de l'instance en cache pour ma.enset.strategy.StrategyImpl1
**********************************
++++++++++++++++++++++ Strategy 1 ++++++++++++++++++++++++++
===================================
```

La deuxième saisie de `StrategyImpl1` ne recrée pas d'objet : l'instance provient du cache.

## 5. Tests

```bash
mvn test
```

`StrategyTest` vérifie : la stratégie par défaut, le changement de stratégie à l'exécution,
le refus de `null`, le chargement par réflexion, le cache (même instance retournée),
les erreurs sur classes invalides et l'instanciation de toutes les stratégies.
