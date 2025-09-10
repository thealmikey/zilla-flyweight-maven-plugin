// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

public enum EnumWithInt32 {
  ONE(1),

  TWO(2),

  THREE(3);

  private final int value;

  EnumWithInt32(int value) {
    this.value = value;
  }

  public int value() {
    return value;
  }

  public static EnumWithInt32 valueOf(int value) {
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
