// TODO: license
package io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.inner;

import io.aklivity.zilla.build.maven.plugins.flyweight.internal.test.types.Flyweight;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class EnumWithUint16FW extends Flyweight {
  private static final int FIELD_OFFSET_VALUE = 0;

  private static final int FIELD_SIZE_VALUE = BitUtil.SIZE_OF_SHORT;

  @Override
  public int limit() {
    return offset() + FIELD_SIZE_VALUE;
  }

  public EnumWithUint16 get() {
    return EnumWithUint16.valueOf(buffer().getShort(offset() + FIELD_OFFSET_VALUE) & 0xFFFF);
  }

  @Override
  public EnumWithUint16FW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null || limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public EnumWithUint16FW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public String toString() {
    return maxLimit() == offset() ? "null" : get().toString();
  }

  public static final class Builder extends Flyweight.Builder<EnumWithUint16FW> {
    private boolean valueSet;

    public Builder() {
      super(new EnumWithUint16FW());
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      return this;
    }

    public Builder set(EnumWithUint16FW value) {
      int newLimit = offset() + value.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(offset(), value.buffer(), value.offset(), value.sizeof());
      limit(newLimit);
      valueSet = true;
      return this;
    }

    public Builder set(EnumWithUint16 value) {
      MutableDirectBuffer buffer = buffer();
      int offset = offset();
      int newLimit = offset + FIELD_SIZE_VALUE;
      checkLimit(newLimit, maxLimit());
      buffer.putShort(offset, (short) (value.value() & 0xFFFF));
      limit(newLimit);
      valueSet = true;
      return this;
    }

    @Override
    public EnumWithUint16FW build() {
      if (!valueSet) {
        throw new IllegalStateException("EnumWithUint16 not set");
      }
      return super.build();
    }
  }
}
