// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

public enum EnumWithUint8 {
  ICHI(201),

  NI(202),

  SAN(203);

  private final int value;

  EnumWithUint8(int value) {
    this.value = value;
  }

  public int value() {
    return value;
  }

  public static EnumWithUint8 valueOf(int value) {
    switch (value) {
      case 201: {
        return ICHI;
      }
      case 202: {
        return NI;
      }
      case 203: {
        return SAN;
      }
    }
    return null;
  }
}
