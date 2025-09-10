// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import org.agrona.collections.Long2ObjectHashMap;

public enum EnumWithUint64 {
  ICHI(4000000001L),

  NI(4000000002L),

  SAN(4000000003L);

  private static final Long2ObjectHashMap<EnumWithUint64> VALUE_BY_LONG;

  static {
    Long2ObjectHashMap<EnumWithUint64> valueByLong = new Long2ObjectHashMap<>(3, 0.9f);
    valueByLong.put(4000000001L, ICHI);
    valueByLong.put(4000000002L, NI);
    valueByLong.put(4000000003L, SAN);
    VALUE_BY_LONG = valueByLong;
  }

  private final long value;

  EnumWithUint64(long value) {
    this.value = value;
  }

  public long value() {
    return value;
  }

  public static EnumWithUint64 valueOf(long value) {
    return VALUE_BY_LONG.get(value);
  }
}
