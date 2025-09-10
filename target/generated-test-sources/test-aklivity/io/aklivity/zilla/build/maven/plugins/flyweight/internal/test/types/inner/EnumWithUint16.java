// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

public enum EnumWithUint16 {
  ICHI(60001),

  NI(60002),

  SAN(60003);

  private final int value;

  EnumWithUint16(int value) {
    this.value = value;
  }

  public int value() {
    return value;
  }

  public static EnumWithUint16 valueOf(int value) {
    switch (value) {
      case 60001: {
        return ICHI;
      }
      case 60002: {
        return NI;
      }
      case 60003: {
        return SAN;
      }
    }
    return null;
  }
}
