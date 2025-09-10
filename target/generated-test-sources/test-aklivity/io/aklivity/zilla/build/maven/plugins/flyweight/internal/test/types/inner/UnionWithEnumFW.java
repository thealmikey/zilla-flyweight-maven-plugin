// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class UnionWithEnumFW extends Flyweight {
  public static final EnumWithVariantOfUint64 KIND_LIST_VALUE = EnumWithVariantOfUint64.TYPE2;

  private final EnumWithVariantOfUint64FW enumWithVariantOfUint64RO = new EnumWithVariantOfUint64FW();

  private ListWithEnumAndVariantWithDefaultFW listValueRO;

  public EnumWithVariantOfUint64 kind() {
    return enumWithVariantOfUint64RO.get();
  }

  public ListWithEnumAndVariantWithDefaultFW listValue() {
    if (listValueRO == null) {
      listValueRO = new ListWithEnumAndVariantWithDefaultFW();
    }
    return listValueRO;
  }

  @Override
  public UnionWithEnumFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    final EnumWithVariantOfUint64FW enumWithVariantOfUint64 = enumWithVariantOfUint64RO.tryWrap(buffer, offset, maxLimit);
    if (enumWithVariantOfUint64 == null) {
      return null;
    }
    switch (kind()) {
      case TYPE2: {
        if (listValue().tryWrap(buffer, offset + enumWithVariantOfUint64.sizeof(), maxLimit) == null) {
          return null;
        }
        break;
      }
      default: {
        break;
      }
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public UnionWithEnumFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    final EnumWithVariantOfUint64FW enumWithVariantOfUint64 = enumWithVariantOfUint64RO.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case TYPE2: {
        listValue().wrap(buffer, offset + enumWithVariantOfUint64.sizeof(), maxLimit);
        break;
      }
      default: {
        break;
      }
    }
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public int limit() {
    switch (kind()) {
      case TYPE2: {
        return listValue().limit();
      }
      default: {
        return offset();
      }
    }
  }

  @Override
  public String toString() {
    switch (kind()) {
      case TYPE2: {
        return String.format("UNION_WITH_ENUM [listValue=%s]", listValue());
      }
      default: {
        return String.format("UNION_WITH_ENUM [unknown]");
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<UnionWithEnumFW> {
    private final EnumWithVariantOfUint64FW.Builder enumWithVariantOfUint64RW = new EnumWithVariantOfUint64FW.Builder();

    private ListWithEnumAndVariantWithDefaultFW.Builder listValueRW;

    public Builder() {
      super(new UnionWithEnumFW());
    }

    public Builder kind(EnumWithVariantOfUint64 value) {
      enumWithVariantOfUint64RW.wrap(buffer(), offset(), maxLimit());
      enumWithVariantOfUint64RW.set(value);
      limit(enumWithVariantOfUint64RW.build().limit());
      return this;
    }

    private ListWithEnumAndVariantWithDefaultFW.Builder listValue() {
      if (listValueRW == null) {
        listValueRW = new ListWithEnumAndVariantWithDefaultFW.Builder();
      }
      return listValueRW.wrap(buffer(), offset() + enumWithVariantOfUint64RW.sizeof(), maxLimit());
    }

    public Builder listValue(ListWithEnumAndVariantWithDefaultFW value) {
      final int fieldCount = value.fieldCount();
      final DirectBuffer fields = value.fields();
      final int length = fields.capacity();
      kind(KIND_LIST_VALUE);
      ListWithEnumAndVariantWithDefaultFW.Builder listValue = listValue();
      listValue.fields(fieldCount, fields, 0, length);
      limit(listValue.build().limit());
      return this;
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }
  }
}
