# Labyrinthe — Java / JavaFX

Implémentation numérique du jeu de société **Labyrinthe**, réalisée dans le cadre de l'UE *Développement d'applications* (semestre 4, Licence Informatique — Université de Lorraine, 2026).

Le jeu oppose 1 à 4 joueurs, humains ou bots, sur un plateau de tuiles que l'on fait pivoter et glisser pour ouvrir des chemins vers ses trésors.

![Menu principal](docs/screenshots/MENU.png)

## Fonctionnalités

- **Multijoueur local** : 1 à 4 joueurs, humains ou bots.
- **Règles officielles** : insertion et rotation de la tuile libre, déplacement sur les cases accessibles, collecte des trésors et retour à la case de départ.
- **Bots** : recherche de plus court chemin (BFS) sur le graphe du plateau et stratégie par simulation Monte-Carlo.
- **Interface JavaFX** : animations, surbrillance des cases accessibles, indicateurs de tour et menus.
- **Sauvegarde** : profils utilisateurs et sauvegarde automatique des parties (SQLite + JSON).
- **Mode console** disponible en complément de l'interface graphique.
- **Tests unitaires** JUnit 5.

| Plateau et joueurs | Mode console |
|---|---|
| ![Partie](docs/screenshots/Joueurs_bots.png) | ![Terminal](docs/screenshots/terminal.png) |

Une démonstration vidéo est disponible dans [`docs/demo.mp4`](docs/demo.mp4).

## Technologies

Java 17 · JavaFX 21 · Maven · SQLite (`sqlite-jdbc`) · Gson · JUnit 5

## Prérequis

- JDK 17 ou supérieur
- Maven 3.9 ou supérieur

## Lancer le projet

```bash
# Version graphique
mvn clean javafx:run

# Version console
mvn exec:java -Dexec.mainClass="labyrinth.LabyrinthCLI"

# Tests
mvn test
```

Pour générer un JAR autonome :

```bash
mvn package
java -jar target/projet-1.0-SNAPSHOT.jar
```

Les ressources (`resources/`) sont chargées relativement au dossier racine du projet : lancez toujours les commandes depuis ce dossier.

## Structure

```
src/
├── labyrinth/
│   ├── model/          # Logique du jeu, plateau, joueurs, stratégies et graphes
│   ├── view/           # Composants JavaFX
│   ├── viewmodel/      # Liaison modèle / vue (MVVM)
│   ├── service/        # Persistance SQLite/JSON et dialogues
│   └── util/           # Utilitaires (graphes, formatage)
test/                   # Tests unitaires JUnit 5
resources/              # Images des tuiles et joueurs
lib/                    # Dépendances locales (labyrinth-util, Gson, SQLite)
docs/                   # Captures d'écran et démo vidéo
```

## Architecture

Le projet suit le pattern **MVVM** : la logique métier est isolée dans `model`, exposée par des propriétés observables dans `viewmodel`, et affichée par `view` (JavaFX pur). La persistance combine JSON (sérialisation de parties) et SQLite (profils et sauvegardes).

## Auteur

Projet réalisé en binôme — Licence Informatique, Université de Lorraine (FST Nancy), 2026.

## Licence

[MIT](LICENSE)
