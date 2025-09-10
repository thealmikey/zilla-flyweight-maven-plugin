// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import org.agrona.collections.Long2ObjectHashMap;

public enum EnumWithInt64 {
  TEN(16L),

  ELEVEN(17L),

  TWELVE(18L);

  private static final Long2ObjectHashMap<EnumWithInt64> VALUE_BY_LONG;

  static {
    Long2ObjectHashMap<EnumWithInt64> valueByLong = new Long2ObjectHashMap<>(3, 0.9f);
    valueByLong.put(16L, TEN);
    valueByLong.put(17L, ELEVEN);
    valueByLong.put(18L, TWELVE);
    VALUE_BY_LONG = valueByLong;
  }

  private final long value;

  EnumWithInt64(long value) {
    this.value = value;
  }

  public long value() {
    return value;
  }

  public static EnumWithInt64 valueOf(long value) {
    return VALUE_BY_LONG.get(value);
  }
}
