package Main;

import Main.Orientations.Orientation;

public class Settings {

  private static Settings settings;
  public double BOARD_LENGTH;
  public double BOARD_HEIGHT;
  public double DEFAULT_ORIENTATION_OF_PIECE;

  public double DEFAULT_ORIENTATION_HITBOX;
  public double DEFAULT_ORIENTATION_RECTANGULAR_HITBOX;
  public double UI_RECTANGLE_ORIENTATION;

  public double SITBOX_RADIUS;

  public double TOLERENCE;
  public double LASER_CHECKDISTANCE;

  private Settings() {
    SITBOX_RADIUS = 48.87;
    BOARD_LENGTH = 650;
    BOARD_HEIGHT = 600;
    DEFAULT_ORIENTATION_HITBOX = 45;
    DEFAULT_ORIENTATION_RECTANGULAR_HITBOX = 58.6;
    TOLERENCE = 1e-9;
    DEFAULT_ORIENTATION_OF_PIECE = 270;
    LASER_CHECKDISTANCE = 1;
    UI_RECTANGLE_ORIENTATION = 45+90;
  }

  public static Settings getSettings() {

    if (settings == null) {
      settings = new Settings();
    }
    return settings;
  }

  public void testSettings() {

    SITBOX_RADIUS = 50;
    BOARD_LENGTH = 800;
    BOARD_HEIGHT = 600;
    DEFAULT_ORIENTATION_HITBOX = 45;
    DEFAULT_ORIENTATION_RECTANGULAR_HITBOX = Math.toDegrees(1.393085726);
    TOLERENCE = 1e-9;
    DEFAULT_ORIENTATION_OF_PIECE = 270;
    LASER_CHECKDISTANCE = 1;
    UI_RECTANGLE_ORIENTATION = 45;
  }
}
