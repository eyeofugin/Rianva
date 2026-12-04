package game.skills.logic;

import framework.graphics.text.Color;

import java.util.List;
import java.util.Random;

public enum Stat {
  LIFE("Life", "LIF", "{009}"),
  CURRENT_LIFE("Life", "CLI", "{009}"),

  ENERGY("Max", "NRG", "{011}"),
  CURRENT_ENERGY("Energy", "CNR", "{011}"),
  FOCUS("Focus", "NRR", "{011}"),

  SHIELD("Shield", "SHI", "{008}"),

  MIND("Mind", "MIN", "{013}"),
  BODY("Body", "BOD", "{014}"),

  DEXTERITY("Dexterity", "DEX", "{015}"),
  LETHALITY("Lethality","LET", "{001}"),
  DODGE("Dodge", "DDG", "{001}"),
  ACCURACY("Accuracy", "ACC", "{001}"),

  ARMOR("Armor", "ARM", "{008}"),
  ENDURANCE("Endurance", "END", "{008}"),
  ARMOR_REDUCTION("Armor Reduction", "ARR", "{008}"),
  ENDURANCE_REDUCTION("Endurance Reduction", "ENR", "{008}"),

  CRIT_CHANCE("Crit Chance", "CRI", "{001}"),
  LIFEGAIN("Lifegain", "LGN", "{001}"),
  LEECH("Leech", "LCH", "{001}");


  private final String translationString;
  private final String iconKey;
  private final String colorKey;
  public static List<Stat> nonResourceStats =
          List.of(
                  Stat.MIND,
                  Stat.BODY,
                  Stat.ARMOR,
                  Stat.ENDURANCE,
                  Stat.DEXTERITY,
                  Stat.ACCURACY,
                  Stat.DODGE,
                  Stat.CRIT_CHANCE,
                  Stat.LETHALITY,
                  Stat.ARMOR_REDUCTION,
                  Stat.ENDURANCE_REDUCTION,
                  Stat.LIFEGAIN,
                  Stat.LEECH
          );
  public static List<Stat> maxStats = List.of(LIFE, ENERGY);

  Stat(String translationString, String iconKey, String colorKey) {
    this.translationString = translationString;
    this.iconKey = iconKey;
    this.colorKey = colorKey;
  }

  public String getTranslationString() {
    return translationString;
  }

  public String getIconKey() {
    return iconKey;
  }

  public String getIconString() {
    return "[" + iconKey + "]";
  }

  public String getFullStringReference() {
    return colorKey + this.name() + getIconString() + Color.WHITE.getCodeString();
  }

  public String getColorKey() {
    return colorKey;
  }

  public static Stat getRdmStat() {

    Stat[] stdStats = new Stat[] {MIND, BODY, DEXTERITY, LETHALITY, DODGE};
    Random random = new Random();
    int rndInt = random.nextInt(5);
    return stdStats[rndInt];
  }

  public String getReference() {
    if (maxStats.contains(this)) {
      return this.getColorKey() + "Max" + Color.WHITE.getCodeString() + this.getIconString();
    }
    return this.getIconString();
  }
}
