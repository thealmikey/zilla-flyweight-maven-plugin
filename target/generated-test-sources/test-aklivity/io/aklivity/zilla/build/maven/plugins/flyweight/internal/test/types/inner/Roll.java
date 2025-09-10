// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

public enum Roll {
  EGG,

  SPRING,

  FORWARD;

  public static Roll valueOf(int ordinal) {
    switch (ordinal) {
      case 0: {
        return EGG;
      }
      case 1: {
        return SPRING;
      }
      case 2: {
        return FORWARD;
      }
    }
    return null;
  }
}
