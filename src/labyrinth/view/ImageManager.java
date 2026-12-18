package labyrinth.view;

import javafx.scene.image.Image;
import labyrinth.model.Direction;
import labyrinth.model.TileKind;

import java.util.HashMap;
import java.util.Map;

public class ImageManager {
  private static final ImageManager INSTANCE = new ImageManager();
  private final Map<String, Image> cache = new HashMap<>();

  private ImageManager() {}

  public static ImageManager getInstance() {
    return INSTANCE;
  }

  public Image getImage(String path) {
    if (!cache.containsKey(path)) {
      // On essaye d'abord le classpath
      var resource = getClass().getResource("/" + path);
      if (resource == null) {
          resource = getClass().getResource(path);
      }
      
      if (resource != null) {
          cache.put(path, new Image(resource.toExternalForm()));
      } else {
          // Fallback : chargement direct depuis le système de fichiers (utile en dev)
          java.io.File file = new java.io.File(path);
          if (file.exists()) {
              cache.put(path, new Image(file.toURI().toString()));
          } else {
              // Deuxième tentative : dans resources/ (si on lance depuis la racine du projet)
              java.io.File fileRes = new java.io.File("resources/" + path);
              if (fileRes.exists()) {
                  cache.put(path, new Image(fileRes.toURI().toString()));
              } else {
                  throw new IllegalArgumentException("Ressource non trouvée : " + path);
              }
          }
      }
    }
    return cache.get(path);
  }


  public Image getTileImage(TileKind kind, Direction direction) {
    String name = "";
    switch (kind) {
      case CORRIDOR:
        name = "corridor";
        break;
      case ELBOW:
        name = "elbow";
        break;
      case T_CROSS:
        name = "tcross";
        break;
    }
    int angle = 0;
    switch (direction) {
      case UP:
        angle = 0;
        break;
      case RIGHT:
        angle = 90;
        break;
      case DOWN:
        angle = 180;
        break;
      case LEFT:
        angle = 270;
        break;
    }

    // Gestion des fichiers existants pour les couloirs (seulement 0 et 90)
    if (kind == TileKind.CORRIDOR) {
        angle %= 180;
    }

    // On vérifie si le fichier elbow-0 existe ou si c'est elbow-90 etc.
    // D'après le dir, on a elbow-0, 90, 180, 270. Donc c'est bon.
    // Pour tcross on a aussi 0, 90, 180, 270.

    String path = "img/tiles/" + name + "-" + angle + ".png";
    return getImage(path);
  }
}
