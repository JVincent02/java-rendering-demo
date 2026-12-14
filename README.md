# Java Rendering Demo

An early Java desktop graphics project using a Swing window, an AWT canvas, and triple buffering. The original `Game.java` contains the game loop and a commented drawing example. The companion `RenderHandler.java` supplies the black background and red oval described in that example. This is a standalone rendering demo.

## Run

With a JDK installed, run the following from the repository root:

```sh
javac -d out src/Game.java src/RenderHandler.java
java -cp out Game
```
