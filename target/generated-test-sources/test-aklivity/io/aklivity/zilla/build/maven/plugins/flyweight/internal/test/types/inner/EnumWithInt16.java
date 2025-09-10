// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

public enum EnumWithInt16 {
  ONE((short) 1),

  TWO((short) 2),

  THREE((short) 3);

  private final short value;

  EnumWithInt16(short value) {
    this.value = value;
  }

  public short value() {
    return value;
  }

  public static EnumWithInt16 valueOf(short value) {
    switch (value) {
      case 1: {
        return ONE;
      }
      case 2: {
        return TWO;
      }
      case 3: {
        return THREE;
      }
    }
    return null;
  }
}
