// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String32FW;

public enum EnumWithString32 {
  BLUE("blue"),

  RED("red"),

  YELLOW("yellow");

  private final String value;

  EnumWithString32(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  public static EnumWithString32 valueOf(String32FW value) {
    String kind = value.asString();
    switch (kind) {
      case "blue": {
        return BLUE;
      }
      case "red": {
        return RED;
      }
      case "yellow": {
        return YELLOW;
      }
    }
    return null;
  }
}
