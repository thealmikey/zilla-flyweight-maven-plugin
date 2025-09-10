// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

public enum EnumWithInt8 {
  ONE((byte) 1),

  TWO((byte) 2),

  THREE((byte) 3),

  FOUR((byte) 4),

  FIVE((byte) 5),

  SIX((byte) 6),

  SEVEN((byte) 7),

  EIGHT((byte) 8),

  NINE((byte) 9),

  TEN((byte) 10),

  ELEVEN((byte) 11);

  private final byte value;

  EnumWithInt8(byte value) {
    this.value = value;
  }

  public byte value() {
    return value;
  }

  public static EnumWithInt8 valueOf(byte value) {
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
      case 4: {
        return FOUR;
      }
      case 5: {
        return FIVE;
      }
      case 6: {
        return SIX;
      }
      case 7: {
        return SEVEN;
      }
      case 8: {
        return EIGHT;
      }
      case 9: {
        return NINE;
      }
      case 10: {
        return TEN;
      }
      case 11: {
        return ELEVEN;
      }
    }
    return null;
  }
}
