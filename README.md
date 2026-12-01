
# TP11 : Collections en Java

## Informations générales

- Module : Programmation Java
- TP : TP11 – Collections
- Langage : Java
- IDE : Eclipse
- Package : ma.projet

## Objectifs du TP

Ce TP a pour objectif de découvrir et maîtriser les principales interfaces et implémentations des Collections en Java :

- List et ArrayList
- Set, HashSet, LinkedHashSet et TreeSet
- Map et HashMap
- Gestion des objets avec les Collections
- Manipulation des données et recherche rapide

---

## Structure du projet

```text
TP11_Collections
└── src
    └── ma.projet
        ├── ShoppingListApp.java
        ├── Task.java
        ├── TaskManager.java
        ├── UniqueWords.java
        ├── SetComparison.java
        ├── BilingualDictionary.java
        ├── Book.java
        ├── Library.java
        └── Main.java
```

---

## Exercice 1 : Liste de courses

### Objectif
Découvrir l'interface List et son implémentation ArrayList.

### Travail réalisé
- Création d'une liste de courses.
- Ajout d'éléments avec add().
- Suppression d'un élément avec remove().
- Vérification avec contains().
- Accès aux éléments avec get().
- Comptage des éléments avec size().

### Résultat
Une liste contenant les articles Pommes et Pain après suppression de Lait.

---

## Exercice 2 : Gestionnaire de tâches

### Objectif
Manipuler une collection d'objets métier.

### Classes créées
- Task.java
- TaskManager.java

### Travail réalisé
- Création de la classe Task.
- Gestion du titre et de l'état d'une tâche.
- Ajout de tâches dans une ArrayList.
- Modification de l'état d'une tâche.
- Affichage des tâches terminées et non terminées.

### Résultat
Un gestionnaire permettant d'ajouter, terminer et filtrer les tâches.

---

## Exercice 3 : Maîtrise des Set

### Objectif
Découvrir Set et comprendre la suppression automatique des doublons.

### Classes créées
- UniqueWords.java
- SetComparison.java

### Travail réalisé
- Utilisation de HashSet pour stocker des mots uniques.
- Comparaison entre HashSet, LinkedHashSet et TreeSet.
- Observation des différences d'ordre.

### Comparaison

| Structure | Comportement |
|---|---|
| HashSet | Aucun ordre garanti |
| LinkedHashSet | Conserve l'ordre d'insertion |
| TreeSet | Trie les éléments |

---

## Exercice 4 : Dictionnaire bilingue

### Objectif
Découvrir l'interface Map et les associations clé-valeur.

### Classe créée
- BilingualDictionary.java

### Travail réalisé
- Création d'un dictionnaire anglais-français.
- Ajout des traductions avec put().
- Recherche avec get().
- Parcours des entrées avec entrySet().
- Utilisation de Map.Entry.

### Exemple

| Anglais | Français |
|---|---|
| cat | chat |
| dog | chien |
| bird | oiseau |

---

## Exercice 5 : Gestion d'une bibliothèque

### Objectif
Développer une application simple de gestion de bibliothèque en combinant List, Set et Map.

### Classes créées
- Book.java
- Library.java
- Main.java

### Travail réalisé

1. Création de la classe Book avec ISBN, titre et auteur.
2. Stockage des livres dans une ArrayList.
3. Gestion des catégories uniques avec HashSet.
4. Indexation des livres par ISBN avec HashMap.
5. Recherche rapide d'un livre par ISBN.
6. Gestion des emprunts avec Map<Book, String>.
7. Restitution des livres empruntés.
8. Vérification du cycle complet d'emprunt et de restitution.

### Collections utilisées

| Collection | Rôle |
|---|---|
| List<Book> | Inventaire des livres |
| Set<String> | Catégories uniques |
| Map<String, Book> | Recherche par ISBN |
| Map<Book, String> | Gestion des emprunts |

---

## Conclusion générale

Ce TP nous a permis de comprendre et de pratiquer les principales interfaces du Framework Collections de Java.

Nous avons appris à :
- Stocker et manipuler des listes d'objets.
- Éliminer automatiquement les doublons.
- Comparer différentes implémentations de Set.
- Associer des clés à des valeurs avec Map.
- Parcourir les collections et rechercher des éléments.
- Construire une application pratique combinant plusieurs structures de données.

L'utilisation des Collections permet d'organiser, de gérer et de manipuler efficacement les données dans les applications Java.

