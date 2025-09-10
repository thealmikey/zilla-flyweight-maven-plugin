// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import org.agrona.collections.Long2ObjectHashMap;

public enum EnumWithVariantOfUint64 {
  TYPE1(0x10L),

  TYPE2(0x11L),

  TYPE3(0x12L),

  TYPE4(0x13L),

  TYPE5(0x14L);

  private static final Long2ObjectHashMap<EnumWithVariantOfUint64> VALUE_BY_LONG;

  static {
    Long2ObjectHashMap<EnumWithVariantOfUint64> valueByLong = new Long2ObjectHashMap<>(5, 0.9f);
    valueByLong.put(0x10L, TYPE1);
    valueByLong.put(0x11L, TYPE2);
    valueByLong.put(0x12L, TYPE3);
    valueByLong.put(0x13L, TYPE4);
    valueByLong.put(0x14L, TYPE5);
    VALUE_BY_LONG = valueByLong;
  }

  private final long value;

  EnumWithVariantOfUint64(long value) {
    this.value = value;
  }

  public long value() {
    return value;
  }

  public static EnumWithVariantOfUint64 valueOf(long value) {
    return VALUE_BY_LONG.get(value);
  }
}
