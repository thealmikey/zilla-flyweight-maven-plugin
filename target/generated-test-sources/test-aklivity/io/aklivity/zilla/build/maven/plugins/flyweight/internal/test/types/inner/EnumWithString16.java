// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.String16FW;

public enum EnumWithString16 {
  BLUE("blue"),

  RED("red"),

  YELLOW("yellow");

  private final String value;

  EnumWithString16(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  public static EnumWithString16 valueOf(String16FW value) {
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
