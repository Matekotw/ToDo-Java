# ToDo-Java

A desktop task board built with **JavaFX** and **MaterialFX**. You can add tasks, move them through statuses, comment on them, and keep everything saved between sessions.

<p align="center">
  <img src="docs/screenshots/1a.png" width="720" alt="Main window with task cards" />
</p>

## Features

- **Task cards** show the title, creation time and a colour-coded status: `ToDo`, `InProgress` or `Done`
- **Task details** let you edit the description, change the status and add comments
- **Validation** with custom exceptions:
  - the title can't be empty and may contain only letters, digits and spaces
  - comments are limited to 100 characters
- **Persistence**: tasks are serialized to `~/.todoapp/tasks.bin`, so they survive a restart
- **Material Design UI** styled with FXML and CSS

## Screenshots

<p>
  <img src="docs/screenshots/2.png" width="49%" alt="ToDo-Java screenshot 2" />
  <img src="docs/screenshots/3a.png" width="49%" alt="ToDo-Java screenshot 3" />
  <img src="docs/screenshots/4a.png" width="49%" alt="ToDo-Java screenshot 4" />
  <img src="docs/screenshots/5a.png" width="49%" alt="ToDo-Java screenshot 5" />
</p>

## Tech stack

- Java 21 (Java Platform Module System, `module-info.java`)
- JavaFX 21 (`controls`, `fxml`)
- [MaterialFX](https://github.com/palexdev/MaterialFX) 11.17
- Gradle with the JavaFX, jlink and Shadow plugins

## Getting started

**Requirements:** JDK 21+ and Gradle.

```bash
git clone https://github.com/Matekotw/ToDo-Java.git
cd ToDo-Java
gradle run
```

You can also open the folder in **IntelliJ IDEA** and run the Gradle task `application > run`.

## Project structure

```
src/main/java/com/todoapp/
├── Launcher.java, Main.java   # entry point, JavaFX application
├── TaskStorage.java           # app data folder (~/.todoapp)
├── controller/                # FXML controllers: board, card, add/view dialogs
├── dto/                       # TaskDTO, TaskList (load/save)
└── exceptions/                # validation exceptions
src/main/resources/com/todoapp/ # FXML views and CSS styles
```

## License

[MIT](LICENSE)
