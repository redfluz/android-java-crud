# Android Java 2026 CRUD

A basic **Create, Read, Update, Delete** example for Android written in Java.
All data is stored locally with **SQLite** - there is no PHP/MySQL backend and
no network permission is needed.

## Screens

- **List** - shows every person stored in the database and has a *Create* button.
- **Form** - creates a new person, or updates/deletes the person you tapped.

## Project structure

```
app/src/main/java/com/youtube/crudyoutube/
├── MainActivity.java          // hosts the navigation graph
├── ListFragment.java          // reads all rows from SQLite
├── FormFragment.java          // create / update / delete one row
├── adapter/
│   └── ReadAdapter.java       // RecyclerView ListAdapter with DiffUtil
├── db/
│   └── DatabaseHelper.java    // SQLiteOpenHelper + CRUD methods
└── model/
    └── DataModel.java         // one person: id, name, age
```

The database `crud.db` contains a single `person` table:

| column      | type                              |
|-------------|-----------------------------------|
| `person_id` | INTEGER PRIMARY KEY AUTOINCREMENT |
| `name`      | TEXT NOT NULL                     |
| `age`       | INTEGER NOT NULL                  |

## Build and run

Open the project in Android Studio and press **Run**, or use the command line:

```bash
./gradlew :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/`.

## Differences from the 2021 version

The old `android-java-crud` project talked to a PHP/MySQL API with Volley and
Gson. This version keeps the same list/form screens but replaces the network
services with a local SQLite database.
